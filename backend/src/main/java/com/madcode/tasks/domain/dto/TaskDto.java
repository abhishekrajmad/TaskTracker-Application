package com.madcode.tasks.domain.dto;

import com.madcode.tasks.domain.entities.TaskPriority;
import com.madcode.tasks.domain.entities.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status
) {
}
