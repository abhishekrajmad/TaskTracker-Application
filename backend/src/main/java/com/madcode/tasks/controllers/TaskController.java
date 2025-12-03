package com.madcode.tasks.controllers;


import com.madcode.tasks.domain.dto.TaskDto;
import com.madcode.tasks.domain.entities.Task;
import com.madcode.tasks.mappers.TaskMapper;
import com.madcode.tasks.services.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/task-lists/{id}/tasks")
public class TaskController {

    public final TaskService taskService;
    public final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @GetMapping
    public List<TaskDto> listTasks(@PathVariable("id") UUID taskListId){
        return taskService.listTasks(taskListId)
                .stream()
                .map(taskMapper::toDto)
                .toList();
    }


    @PostMapping
    public TaskDto createTask(@PathVariable("id")UUID taskListId,
                              @RequestBody TaskDto taskDto){
        Task createdTask = taskService.createTask(
                taskListId,
                taskMapper.fromDto(taskDto)
        );

        return taskMapper.toDto(createdTask);
    }


    @GetMapping("/{task-id}")
    public Optional<TaskDto> getTask(
            @PathVariable("id") UUID taskListId,
            @PathVariable("task-id") UUID taskId
    ){
        return taskService.getTask(taskListId, taskId)
                .map(taskMapper::toDto);
    }

    @PutMapping("/{task-id}")
    public TaskDto updateTask(
            @PathVariable("id") UUID taskListId,
            @PathVariable("task-id") UUID taskId,
            @RequestBody TaskDto taskDto
    ){
        Task updatedTask = taskService.updateTask(
                taskListId,
                taskId,
                taskMapper.fromDto(taskDto));

        return taskMapper.toDto(updatedTask);
    }

    @DeleteMapping("/{task-id}")
    public void deleteTask(
            @PathVariable("id") UUID taskListId,
            @PathVariable("task-id") UUID taskId
    ){
        taskService.deleteTask(taskListId, taskId);
    }
}
