package com.mani.taskmanager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TaskAssignmentResponse {
    private Long assignmentId;

    private String studentName;

    private String taskTitle;

    private String status;
}
