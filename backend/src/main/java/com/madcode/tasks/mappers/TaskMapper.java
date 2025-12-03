package com.madcode.tasks.mappers;

import com.madcode.tasks.domain.dto.TaskDto;
import com.madcode.tasks.domain.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
