package com.mani.taskmanager.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class User {
 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
 private String name;
 @Column(unique = true)
    private String email;
 private String password;
 private String role;
}
