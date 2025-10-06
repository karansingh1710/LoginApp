package com.karan.repo;

import com.karan.dao.Feedback;
import com.karan.dao.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepo extends JpaRepository<Feedback, Long> {
    Feedback findByUser(User user);
}
