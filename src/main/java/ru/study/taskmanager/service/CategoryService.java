package ru.study.taskmanager.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.study.taskmanager.dto.category.CategoryCreateRequest;
import ru.study.taskmanager.dto.category.CategoryResponse;
import ru.study.taskmanager.dto.category.CategoryUpdateRequest;
import ru.study.taskmanager.dto.task.TaskResponse;
import ru.study.taskmanager.exception.ConflictException;
import ru.study.taskmanager.exception.ResourceNotFoundException;
import ru.study.taskmanager.mapper.CategoryMapper;
import ru.study.taskmanager.mapper.TaskMapper;
import ru.study.taskmanager.model.Category;
import ru.study.taskmanager.repository.CategoryRepository;
import ru.study.taskmanager.repository.TaskRepository;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final TaskRepository taskRepository;

    public CategoryService(CategoryRepository categoryRepository, TaskRepository taskRepository) {
        this.categoryRepository = categoryRepository;
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> findAll() {
        return categoryRepository.findAll(Sort.by(Sort.Direction.ASC, "id"))
                .stream()
                .map(CategoryMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CategoryResponse findById(Long id) {
        return CategoryMapper.toResponse(getCategoryEntity(id));
    }

    @Transactional(readOnly = true)
    public CategoryResponse findBySlug(String slug) {
        return CategoryMapper.toResponse(getCategoryEntityBySlug(slug));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findTasksByCategoryId(Long categoryId) {
        getCategoryEntity(categoryId);

        return taskRepository.findByCategoryIdOrderByCreatedAtDesc(categoryId)
                .stream()
                .map(TaskMapper::toResponse)
                .toList();
    }

    @Transactional
    public CategoryResponse create(CategoryCreateRequest request) {
        checkNameIsFree(request.name(), null);
        checkSlugIsFree(request.slug(), null);

        Category category = new Category();
        category.setName(request.name());
        category.setSlug(request.slug());
        category.setDescription(request.description());

        return CategoryMapper.toResponse(categoryRepository.save(category));
    }

    @Transactional
    public CategoryResponse update(Long id, CategoryUpdateRequest request) {
        Category category = getCategoryEntity(id);

        checkNameIsFree(request.name(), id);
        checkSlugIsFree(request.slug(), id);

        category.setName(request.name());
        category.setSlug(request.slug());
        category.setDescription(request.description());

        return CategoryMapper.toResponse(categoryRepository.saveAndFlush(category));
    }

    @Transactional
    public void delete(Long id) {
        Category category = getCategoryEntity(id);

        if (taskRepository.existsByCategoryId(id)) {
            throw new ConflictException("Нельзя удалить категорию, пока в ней есть задачи");
        }

        categoryRepository.delete(category);
    }

    @Transactional(readOnly = true)
    public Category getCategoryEntity(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Категория с id=%d не найдена".formatted(id)));
    }

    @Transactional(readOnly = true)
    public Category getCategoryEntityBySlug(String slug) {
        return categoryRepository.findBySlugIgnoreCase(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Категория со slug=%s не найдена".formatted(slug)));
    }

    private void checkNameIsFree(String name, Long currentCategoryId) {
        categoryRepository.findByNameIgnoreCase(name)
                .filter(category -> currentCategoryId == null || !category.getId().equals(currentCategoryId))
                .ifPresent(category -> {
                    throw new ConflictException("Категория с таким названием уже существует");
                });
    }

    private void checkSlugIsFree(String slug, Long currentCategoryId) {
        categoryRepository.findBySlugIgnoreCase(slug)
                .filter(category -> currentCategoryId == null || !category.getId().equals(currentCategoryId))
                .ifPresent(category -> {
                    throw new ConflictException("Категория с таким slug уже существует");
                });
    }
}
