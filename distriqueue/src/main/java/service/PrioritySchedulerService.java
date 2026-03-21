package com.scholarship.distriqueue.service;

import com.scholarship.distriqueue.model.Task;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;
import java.util.Set;

@Service
public class PrioritySchedulerService {
    private final RedisTemplate<String, Object> redisTemplate;
    private static final String QUEUE_KEY = "distriqueue:priority_tasks";

    public PrioritySchedulerService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void scheduleTask(Task task) {
        redisTemplate.opsForZSet().add(QUEUE_KEY, task, task.priority());
    }

    public Task fetchNextTask() {
        ZSetOperations<String, Object> zSetOps = redisTemplate.opsForZSet();
        // Atomic pull: fetch highest priority (score)
        Set<Object> tasks = zSetOps.reverseRange(QUEUE_KEY, 0, 0);

        if (tasks != null && !tasks.isEmpty()) {
            Task task = (Task) tasks.iterator().next();
            // Critical Section: ensure no other node picks this task
            if (Boolean.TRUE.equals(zSetOps.remove(QUEUE_KEY, task))) {
                return task;
            }
        }
        return null;
    }
}