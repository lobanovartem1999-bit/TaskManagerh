package ru.study.taskmanager.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.study.taskmanager.dto.user.UserCreateRequest;
import ru.study.taskmanager.dto.user.UserResponse;
import ru.study.taskmanager.dto.user.UserUpdateRequest;
import ru.study.taskmanager.exception.ConflictException;
import ru.study.taskmanager.exception.ResourceNotFoundException;
import ru.study.taskmanager.mapper.UserMapper;
import ru.study.taskmanager.model.User;
import ru.study.taskmanager.repository.TaskRepository;
import ru.study.taskmanager.repository.UserRepository;

import java.util.List;

/**
 * Бизнес-логика пользователей.
 *
 * Контроллер принимает HTTP-запрос, а сервис решает, что именно нужно сделать.
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public UserService(UserRepository userRepository, TaskRepository taskRepository) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return userRepository.findAll(Sort.by(Sort.Direction.ASC, "id"))
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        return UserMapper.toResponse(getUserEntity(id));
    }

    @Transactional
    public UserResponse create(UserCreateRequest request) {
        if (userRepository.existsByEmailIgnoreCase(request.email())) {
            throw new ConflictException("Пользователь с таким email уже существует");
        }

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());

        return UserMapper.toResponse(userRepository.save(user));
    }

    @Transactional
    public UserResponse update(Long id, UserUpdateRequest request) {
        User user = getUserEntity(id);

        userRepository.findByEmailIgnoreCase(request.email())
                .filter(existingUser -> !existingUser.getId().equals(id))
                .ifPresent(existingUser -> {
                    throw new ConflictException("Другой пользователь уже использует этот email");
                });

        user.setName(request.name());
        user.setEmail(request.email());

        return UserMapper.toResponse(userRepository.saveAndFlush(user));
    }

    @Transactional
    public void delete(Long id) {
        User user = getUserEntity(id);

        if (taskRepository.existsByUserId(id)) {
            throw new ConflictException("Нельзя удалить пользователя, пока у него есть задачи");
        }

        userRepository.delete(user);
    }

    /**
     * Метод возвращает entity для внутренних операций других сервисов.
     */
    @Transactional(readOnly = true)
    public User getUserEntity(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь с id=%d не найден".formatted(id)));
    }
}
