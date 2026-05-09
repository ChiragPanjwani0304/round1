package com.jforce.feedback.service;

import com.jforce.feedback.model.Feedback;
import com.jforce.feedback.model.User;
import com.jforce.feedback.repository.FeedbackRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    public List<Feedback> getFeedbackByUser(User user) {
        return feedbackRepository.findByUser(user);
    }

    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    public Optional<Feedback> getFeedbackById(Long id) {
        return feedbackRepository.findById(id);
    }

    public void saveFeedback(String content, User user) {
        Feedback feedback = new Feedback();
        feedback.setContent(content);
        feedback.setSubmittedDate(LocalDate.now());
        feedback.setUser(user);
        feedbackRepository.save(feedback);
    }

    public void updateFeedback(Long id, String content, User user) {
        feedbackRepository.findByIdAndUser(id, user).ifPresent(feedback -> {
            feedback.setContent(content);
            feedbackRepository.save(feedback);
        });
    }

    public void adminUpdateFeedback(Long id, String content) {
        feedbackRepository.findById(id).ifPresent(feedback -> {
            feedback.setContent(content);
            feedbackRepository.save(feedback);
        });
    }

    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }
}
