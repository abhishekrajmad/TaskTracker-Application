//package com.madcode.tasks.controllers;
//
//import com.madcode.tasks.domain.dto.TaskListDto;
//import com.madcode.tasks.domain.entities.TaskList;
//import com.madcode.tasks.mappers.TaskListMapper;
//import com.madcode.tasks.services.TaskListService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin
//@RequestMapping(path = "/task-lists")
//public class TaskListController {
//
//    private final TaskListService taskListService;
//    private final TaskListMapper taskListMapper;
//
//    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
//        this.taskListService = taskListService;
//        this.taskListMapper = taskListMapper;
//    }
//
//    @GetMapping
//    public List<TaskListDto> listTaskLists(){
//        return taskListService.listTaskLists()
//                .stream()
//                .map(taskListMapper::toDto)
//                .toList();
//    }
//
//    @PostMapping
//    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto){
//        TaskList createdTaskList = taskListService.createTaskList(
//                taskListMapper.fromDto(taskListDto)
//        );
//        return taskListMapper.toDto(createdTaskList);
//    }
//
//}


package com.madcode.tasks.controllers;

import com.madcode.tasks.domain.dto.TaskListDto;
import com.madcode.tasks.domain.entities.TaskList;
import com.madcode.tasks.mappers.TaskListMapper;
import com.madcode.tasks.services.TaskListService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/task-lists")
public class TaskListController {

    private final TaskListService taskListService;
    private final TaskListMapper taskListMapper;

    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
        this.taskListService = taskListService;
        this.taskListMapper = taskListMapper;
    }

    // GET /api/task-lists
    @GetMapping
    public List<TaskListDto> listTaskLists() {
        return taskListService.listTaskLists()
                .stream()
                .map(taskListMapper::toDto)
                .toList();
    }

    // GET /api/task-lists/{id}
    @GetMapping("/{id}")
    public Optional<TaskListDto> getTaskList(@PathVariable("id") UUID taskListId) {
        return taskListService.getTaskList(taskListId).map(taskListMapper::toDto);
    }

    // POST /api/task-lists
    @PostMapping
    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto) {
        TaskList createdTaskList = taskListService.createTaskList(
                taskListMapper.fromDto(taskListDto)
        );
        return taskListMapper.toDto(createdTaskList);
    }

    // PUT /api/task-lists/{id}
    @PutMapping("/{id}")
    public TaskListDto updateTaskList(@PathVariable("id") UUID taskListId,
                                      @RequestBody TaskListDto taskListDto) {
        TaskList updatedTaskList = taskListService.updateTaskList(
                taskListId,
                taskListMapper.fromDto(taskListDto)
        );
        return taskListMapper.toDto(updatedTaskList);
    }

    // DELETE /api/task-lists/{id}
    @DeleteMapping("/{id}")
    public void deleteTaskList(@PathVariable("id") UUID id) {
        taskListService.deleteTaskList(id);
    }
}
