package ru.study.taskmanager.mapper;

import ru.study.taskmanager.dto.task.TaskResponse;
import ru.study.taskmanager.model.Task;

public final class TaskMapper {

    private TaskMapper() {
    }

    public static TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getStatus().getTitle(),
                task.getPriority(),
                task.getPriority().getTitle(),
                task.getDueDate(),
                UserMapper.toShortResponse(task.getUser()),
                CategoryMapper.toResponse(task.getCategory()),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
