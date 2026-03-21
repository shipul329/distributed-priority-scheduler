package com.scholarship.distriqueue.worker;

import com.scholarship.distriqueue.model.Task;
import com.scholarship.distriqueue.service.PrioritySchedulerService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TaskWorker {
    private final PrioritySchedulerService schedulerService;

    public TaskWorker(PrioritySchedulerService schedulerService) {
        this.schedulerService = schedulerService;
    }

    @Scheduled(fixedDelay = 500) // Poll every half second
    public void run() {
        Task task = schedulerService.fetchNextTask();
        if (task != null) {
            System.out.println("Node [" + Thread.currentThread().getName() + "] Processing: " + task.payload());
        }
    }
}