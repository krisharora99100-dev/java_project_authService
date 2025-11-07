package com.Krish.authService_JavaProject.repository;

import com.Krish.authService_JavaProject.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
