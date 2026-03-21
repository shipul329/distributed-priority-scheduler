package com.scholarship.distriqueue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DistriQueueApplication {
    public static void main(String[] args) {
        SpringApplication.run(DistriQueueApplication.class, args);
    }
}