package com.Krish.authService_JavaProject.service;

import com.Krish.authService_JavaProject.model.User;
import com.Krish.authService_JavaProject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public  User registerUser(String username, String password){
        String encodedPassword = passwordEncoder.encode(password);
        User user = new User();   // uses @NoArgsConstructor ✅
        user.setUsername(username);
        user.setPassword(encodedPassword);
        user.setRole("USER");
        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    public boolean checkPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

}
