package com.mani.taskmanager.service;

import com.mani.taskmanager.dto.TaskAssignmentResponse;
import com.mani.taskmanager.model.Task;
import com.mani.taskmanager.model.User;
import com.mani.taskmanager.repository.TaskRepository;
import com.mani.taskmanager.repository.UserRepository;
import org.springframework.security.core.Authentication;
import com.mani.taskmanager.model.AssignmentStatus;
import com.mani.taskmanager.model.TaskAssignment;
import com.mani.taskmanager.repository.TaskAssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskAssignmentService {
    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TaskAssignmentRepository taskAssignmentRepository;

    public TaskAssignmentResponse addAssignments(TaskAssignment taskAssignment){
       Long userId=taskAssignment.getUser().getUserId();
       Long taskId=taskAssignment.getTask().getId();
       User user = userRepository.findById(userId).orElseThrow();
        Task task =taskRepository.findById(taskId).orElseThrow();
        taskAssignment.setUser(user);
        taskAssignment.setTask(task);
        TaskAssignment savedAssignment=taskAssignmentRepository.save(taskAssignment);
        return new TaskAssignmentResponse(savedAssignment.getId(),savedAssignment.getUser().getName(),
                savedAssignment.getTask().getTitle(),savedAssignment.getStatus().toString());


    }

    public List<TaskAssignment> getAllAssignments(){

        return taskAssignmentRepository.findAll();
    }
    public List<TaskAssignment> getAssignmentsByUserId(Long userId){
        return taskAssignmentRepository.findByUserUserId(userId);
    }
    public String updateStatus(Long assignmentId, AssignmentStatus status, Authentication authentication){

        TaskAssignment assignment = taskAssignmentRepository.findById(assignmentId).orElse(null);
        if(assignment == null){
            return "Assignment Not Found";
        }

        String loggedInEmail = authentication.getName();

        String assignmentOwner = assignment.getUser().getEmail();

        boolean isAdmin = authentication.getAuthorities().stream().anyMatch(auth -> auth.getAuthority()
                                        .equals("ROLE_ADMIN"));

        if(!assignmentOwner.equals(loggedInEmail) && !isAdmin){
            return "Access Denied";
        }

        assignment.setStatus(status);

        taskAssignmentRepository.save(assignment);

        return "Status Updated";
    }

}
