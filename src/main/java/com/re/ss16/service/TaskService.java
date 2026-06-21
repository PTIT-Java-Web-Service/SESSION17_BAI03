package com.re.ss16.service;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service("taskService")
public class TaskService {

    public boolean isTaskOwner(UUID taskId, String username) {
        return true;
    }

    public String getTaskCreator(UUID taskId) {
        return "some_username";
    }
}
