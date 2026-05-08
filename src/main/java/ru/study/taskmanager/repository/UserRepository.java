package ru.study.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.study.taskmanager.model.User;

import java.util.Optional;

/**
 * Репозиторий пользователя.
 *
 * JpaRepository уже содержит готовые методы:
 * findAll, findById, save, deleteById и другие.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmailIgnoreCase(String email);

    Optional<User> findByEmailIgnoreCase(String email);
}
