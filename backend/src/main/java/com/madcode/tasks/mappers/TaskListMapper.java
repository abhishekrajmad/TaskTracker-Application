package com.madcode.tasks.mappers;

import com.madcode.tasks.domain.dto.TaskListDto;
import com.madcode.tasks.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
