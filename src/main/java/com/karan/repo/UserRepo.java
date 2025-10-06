package com.karan.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.karan.dao.User;

public interface UserRepo extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
