package ru.study.taskmanager.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.study.taskmanager.dto.task.TaskCreateRequest;
import ru.study.taskmanager.dto.task.TaskResponse;
import ru.study.taskmanager.dto.task.TaskUpdateRequest;
import ru.study.taskmanager.repository.TaskRepository;
import ru.study.taskmanager.service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "Задачи", description = "CRUD операции с задачами и фильтрация по категориям")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @Operation(
            summary = "Получить задачи",
            description = "Можно получить все задачи или отфильтровать их по categoryId, categorySlug и userId"
    )
    public List<TaskResponse> findAll(
            @Parameter(description = "ID категории", example = "1")
            @RequestParam(required = false) Long categoryId,

            @Parameter(description = "Slug категории", example = "work")
            @RequestParam(required = false) String categorySlug,

            @Parameter(description = "ID пользователя", example = "1")
            @RequestParam(required = false) Long userId
    ) {
        return taskService.findAll(categoryId, categorySlug, userId);
    }

    @PutMapping("/user/{id}")
    @Operation(summary = "Получить задачи пользователя")
    public List<TaskResponse> findTaskByUserId(@PathVariable Long id){
        return taskService.getTaskByUserId(id);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить задачу по ID")
    public TaskResponse findById(@PathVariable Long id) {
        return taskService.findById(id);
    }

    @GetMapping("/by-category-slug/{slug}")
    @Operation(summary = "Получить задачи по slug категории")
    public List<TaskResponse> findByCategorySlug(@PathVariable String slug) {
        return taskService.findByCategorySlug(slug);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать задачу")
    public TaskResponse create(@Valid @RequestBody TaskCreateRequest request) {
        return taskService.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Полностью обновить задачу")
    public TaskResponse update(@PathVariable Long id, @Valid @RequestBody TaskUpdateRequest request) {
        return taskService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить задачу")
    public void delete(@PathVariable Long id) {
        taskService.delete(id);
    }
}
