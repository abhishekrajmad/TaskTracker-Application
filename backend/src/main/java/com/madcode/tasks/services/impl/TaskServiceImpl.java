package com.madcode.tasks.services.impl;

import com.madcode.tasks.domain.entities.Task;
import com.madcode.tasks.domain.entities.TaskList;
import com.madcode.tasks.domain.entities.TaskPriority;
import com.madcode.tasks.domain.entities.TaskStatus;
import com.madcode.tasks.repositories.TaskListRepository;
import com.madcode.tasks.repositories.TaskRepository;
import com.madcode.tasks.services.TaskService;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    public TaskServiceImpl(TaskRepository taskRepository, TaskListRepository taskListRepository) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<Task> listTasks(UUID taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Transactional
    /*We used this tag here, coz when more than one calls to the database(to
     avoid the issue of data missing when database called multiple times and
     making sure that each of those methods operates inside of single database
     transaction and is rolled back if there are any exceptions) using
     TaskRepository.It is a good practice to use transactional annotation when
     you have multiple calls of a Repository and if you have user-defined
     methods which are not available in the JpaRepository class
     For Example refer the delete method of TaskService
     */
    @Override
    public Task createTask(UUID taskListId, Task task) {
        if(null != task.getId()){
            throw new IllegalArgumentException("Task already has an ID");
        }
        if(null == task.getTitle() || task.getTitle().isBlank()){
            throw new IllegalArgumentException("Task must have a title.");
        }

        TaskPriority taskPriority = Optional.ofNullable(task.getPriority())
                .orElse(TaskPriority.MEDIUM);

        TaskStatus taskStatus = TaskStatus.OPEN;

        TaskList taskList = taskListRepository.findById(taskListId).
                orElseThrow(() -> new IllegalArgumentException("Invalid tasklist ID!"));

        Task taskToSave = new Task(
                null,
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                taskPriority,
                taskStatus,
                taskList,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        return taskRepository.save(taskToSave);
    }

    @Override
    public Optional<Task> getTask(UUID taskListId, UUID taskId) {
        return taskRepository.findByTaskListIdAndId(taskListId, taskId);
    }

    @Transactional
    /*We used this tag here, coz when more than one calls to the database(to
     avoid the issue of data missing when database called multiple times) using
     TaskRepository.It is a good practice to use transactional annotation when
     you have multiple calls of a Repository and if you have user-defined
     methods which are not available in the JpaRepository class
     For Example refer the delete method of TaskService
     */
    @Override
    public Task updateTask(UUID taskListId, UUID taskId, Task task) {
        if(null == task.getId()){
            throw new IllegalArgumentException("Task must have a ID.");
        }
        if(!Objects.equals(taskId, task.getId())){
            throw new IllegalArgumentException("No task found with the ID.");
        }
        if(null == task.getPriority()){
            throw new IllegalArgumentException("Task must have a valid priority");
        }
        if(null == task.getStatus()){
            throw new IllegalArgumentException("Task must have a valid status");
        }

        Task existingTask = taskRepository.findByTaskListIdAndId(taskListId, taskId)
                .orElseThrow(()-> new IllegalArgumentException("Task not found"));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        existingTask.setPriority(task.getPriority());
        existingTask.setStatus(task.getStatus());
        existingTask.setUpdated(LocalDateTime.now());

        return taskRepository.save(existingTask);
    }

    @Transactional
    @Override
    public void deleteTask(UUID taskListId, UUID taskId) {
        taskRepository.deleteByTaskListIdAndId(taskListId,taskId);
        // deleteByTaskListIdAndId() is a user-defined method in TaskRepository class
    }
}
