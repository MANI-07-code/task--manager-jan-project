package com.mani.taskmanager.controller;

import com.mani.taskmanager.dto.TaskAssignmentResponse;
import org.springframework.security.core.Authentication;
import com.mani.taskmanager.model.AssignmentStatus;
import com.mani.taskmanager.model.TaskAssignment;
import com.mani.taskmanager.service.TaskAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assignment")
public class TaskAssignmentController {
    @Autowired
    private TaskAssignmentService taskAssignmentService;
    @PostMapping("/add")
    public TaskAssignmentResponse addAssignment(@RequestBody TaskAssignment taskAssignment){
        return taskAssignmentService.addAssignments(taskAssignment);
    }
    @GetMapping("/user/{id}")
    public List<TaskAssignment> getAssignmentsByUserId(@PathVariable Long id){

        return taskAssignmentService.getAssignmentsByUserId(id);
    }
    @GetMapping("/all")
    public List<TaskAssignment> getAllAssignments(){

        return taskAssignmentService.getAllAssignments();
    }

    @PutMapping("/update-status/{id}")
    public String updateStatus(@PathVariable Long id, @RequestParam AssignmentStatus status, Authentication authentication){

        return taskAssignmentService.updateStatus(id, status, authentication);
    }
}
