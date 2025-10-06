package com.karan.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.karan.dao.User;
import com.karan.repo.UserRepo;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepository;

    public String registerUser(User user) {
        if (userRepository.findByEmail(user.getEmail()) != null) {
            return "Email already exists!";
        }
        userRepository.save(user);
        return "User registered successfully!";
    }

    public String loginUser(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user == null) return "User not found!";
        if (!user.getPassword().equals(password)) return "Incorrect password!";
        return "Login successful!";
    }
}
