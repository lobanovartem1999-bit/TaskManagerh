package ru.study.taskmanager.mapper;

import ru.study.taskmanager.dto.user.UserResponse;
import ru.study.taskmanager.dto.user.UserShortResponse;
import ru.study.taskmanager.model.User;

/**
 * Ручной mapper между entity User и DTO.
 *
 * В учебном проекте полезно увидеть преобразование явно.
 * В больших проектах часто используют MapStruct, но здесь он не нужен.
 */
public final class UserMapper {

    private UserMapper() {
    }

    public static UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    public static UserShortResponse toShortResponse(User user) {
        return new UserShortResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
}
