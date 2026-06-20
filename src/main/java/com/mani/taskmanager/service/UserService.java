package com.mani.taskmanager.service;

import com.mani.taskmanager.dto.LoginRequest;
import com.mani.taskmanager.model.User;
import com.mani.taskmanager.repository.UserRepository;
import com.mani.taskmanager.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
   private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public User saveUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public String loginUser(LoginRequest loginRequest){

        User user = userRepository
                .findByEmail(loginRequest.getEmail())
                .orElse(null);
        if(user ==null){
            return "user not found";
        }

        boolean matched =
                passwordEncoder.matches(
                        loginRequest.getPassword(),
                        user.getPassword());

        if(matched){

            return jwtUtil.generateToken(
                    user.getEmail()
            );
        }

        return "Invalid Password";
    }

}
