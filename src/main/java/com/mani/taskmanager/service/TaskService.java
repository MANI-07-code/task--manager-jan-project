package com.mani.taskmanager.service;

import com.mani.taskmanager.model.Task;
import com.mani.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;
    public Task saveTask(Task task){

        return taskRepository.save(task);
    }
    public List<Task> getAllTasks(){

        return taskRepository.findAll();
    }
}
