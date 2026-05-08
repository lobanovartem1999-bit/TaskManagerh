package ru.study.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.study.taskmanager.model.Task;

import java.util.List;

/**
 * Репозиторий задач.
 */
public interface TaskRepository extends JpaRepository<Task, Long> {

    boolean existsByUserId(Long userId);

    boolean existsByCategoryId(Long categoryId);

    @EntityGraph(attributePaths = {"user", "category"})
    List<Task> findByCategoryIdOrderByCreatedAtDesc(Long categoryId);

    @EntityGraph(attributePaths = {"user", "category"})
    List<Task> findByCategorySlugIgnoreCaseOrderByCreatedAtDesc(String slug);

    List<Task> findAllByUserId(Long id);


    /**
     * Гибкий запрос для списка задач.
     * Если параметр null, соответствующий фильтр не применяется.
     */
    @Query("""
            select task
            from Task task
            where (:categoryId is null or task.category.id = :categoryId)
              and (:categorySlug is null or lower(task.category.slug) = lower(:categorySlug))
              and (:userId is null or task.user.id = :userId)
            order by task.createdAt desc
            """)
    @EntityGraph(attributePaths = {"user", "category"})
    List<Task> findWithFilters(
            @Param("categoryId") Long categoryId,
            @Param("categorySlug") String categorySlug,
            @Param("userId") Long userId
    );
}
