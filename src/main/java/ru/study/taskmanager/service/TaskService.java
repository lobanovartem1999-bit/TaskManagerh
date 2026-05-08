package ru.study.taskmanager.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.study.taskmanager.dto.task.TaskCreateRequest;
import ru.study.taskmanager.dto.task.TaskResponse;
import ru.study.taskmanager.dto.task.TaskUpdateRequest;
import ru.study.taskmanager.exception.BadRequestException;
import ru.study.taskmanager.exception.ResourceNotFoundException;
import ru.study.taskmanager.mapper.TaskMapper;
import ru.study.taskmanager.model.Category;
import ru.study.taskmanager.model.Task;
import ru.study.taskmanager.model.TaskPriority;
import ru.study.taskmanager.model.TaskStatus;
import ru.study.taskmanager.model.User;
import ru.study.taskmanager.repository.TaskRepository;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserService userService;
    private final CategoryService categoryService;

    public TaskService(TaskRepository taskRepository, UserService userService, CategoryService categoryService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
        this.categoryService = categoryService;
    }

    /**
     * Возвращает список задач с необязательными фильтрами.
     *
     * Примеры:
     * - /api/tasks
     * - /api/tasks?categoryId=1
     * - /api/tasks?categorySlug=work
     * - /api/tasks?userId=1
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> findAll(Long categoryId, String categorySlug, Long userId) {
        if (categoryId != null && categorySlug != null) {
            throw new BadRequestException("Используйте только один фильтр категории: categoryId или categorySlug");
        }

        if (categoryId != null) {
            categoryService.getCategoryEntity(categoryId);
        }
        if (categorySlug != null && !categorySlug.isBlank()) {
            categoryService.getCategoryEntityBySlug(categorySlug);
        }
        if (userId != null) {
            userService.getUserEntity(userId);
        }

        return taskRepository.findWithFilters(categoryId, normalizeBlank(categorySlug), userId)
                .stream()
                .map(TaskMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse findById(Long id) {
        return TaskMapper.toResponse(getTaskEntity(id));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findByCategorySlug(String slug) {
        categoryService.getCategoryEntityBySlug(slug);

        return taskRepository.findByCategorySlugIgnoreCaseOrderByCreatedAtDesc(slug)
                .stream()
                .map(TaskMapper::toResponse)
                .toList();
    }

    @Transactional
    public TaskResponse create(TaskCreateRequest request) {
        User user = userService.getUserEntity(request.userId());
        Category category = categoryService.getCategoryEntity(request.categoryId());

        Task task = new Task();
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setStatus(defaultStatus(request.status()));
        task.setPriority(defaultPriority(request.priority()));
        task.setDueDate(request.dueDate());
        task.setUser(user);
        task.setCategory(category);

        return TaskMapper.toResponse(taskRepository.save(task));
    }

    @Transactional
    public TaskResponse update(Long id, TaskUpdateRequest request) {
        Task task = getTaskEntity(id);
        User user = userService.getUserEntity(request.userId());
        Category category = categoryService.getCategoryEntity(request.categoryId());

        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setStatus(request.status());
        task.setPriority(request.priority());
        task.setDueDate(request.dueDate());
        task.setUser(user);
        task.setCategory(category);

        return TaskMapper.toResponse(taskRepository.saveAndFlush(task));
    }

    @Transactional
    public void delete(Long id) {
        Task task = getTaskEntity(id);
        taskRepository.delete(task);
    }

    @Transactional(readOnly = true)
    public Task getTaskEntity(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Задача с id=%d не найдена".formatted(id)));
    }

    private TaskStatus defaultStatus(TaskStatus status) {
        return status == null ? TaskStatus.TODO : status;
    }

    private TaskPriority defaultPriority(TaskPriority priority) {
        return priority == null ? TaskPriority.MEDIUM : priority;
    }

    private String normalizeBlank(String value) {
        return value == null || value.isBlank() ? null : value;
    }

    public List<TaskResponse> getTaskByUserId(Long id) {
        List<Task> byUserId = taskRepository.findAllByUserId(id);
        List<TaskResponse> taskResponse = byUserId.stream()
                .map(TaskMapper::toResponse)
                .toList();
        return taskResponse;
    }
}
