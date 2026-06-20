package com.mani.taskmanager.repository;

import com.mani.taskmanager.model.TaskAssignment;
import com.mani.taskmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskAssignmentRepository extends JpaRepository<TaskAssignment,Long> {
    List<TaskAssignment> findByUserUserId(Long userId);
}
