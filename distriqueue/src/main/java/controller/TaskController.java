package com.scholarship.distriqueue.controller;

import com.scholarship.distriqueue.model.Task;
import com.scholarship.distriqueue.service.PrioritySchedulerService;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final PrioritySchedulerService schedulerService;

    public TaskController(PrioritySchedulerService schedulerService) {
        this.schedulerService = schedulerService;
    }

    @PostMapping
    public String addTask(@RequestParam String payload, @RequestParam int priority) {
        Task task = new Task(UUID.randomUUID().toString(), payload, priority);
        schedulerService.scheduleTask(task);
        return "Task " + task.id() + " added with priority " + priority;
    }
}