package ru.study.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.study.taskmanager.model.Category;

import java.util.Optional;

/**
 * Репозиторий категорий.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsBySlugIgnoreCase(String slug);

    Optional<Category> findBySlugIgnoreCase(String slug);

    Optional<Category> findByNameIgnoreCase(String name);
}
