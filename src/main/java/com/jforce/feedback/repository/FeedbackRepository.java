package com.jforce.feedback.repository;

import com.jforce.feedback.model.Feedback;
import com.jforce.feedback.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByUser(User user);
    Optional<Feedback> findByIdAndUser(Long id, User user);
}
