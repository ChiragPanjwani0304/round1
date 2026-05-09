package com.jforce.feedback.controller;

import com.jforce.feedback.model.Feedback;
import com.jforce.feedback.model.User;
import com.jforce.feedback.service.FeedbackService;
import com.jforce.feedback.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/feedback")
public class FeedbackController {

    private final FeedbackService feedbackService;
    private final UserService userService;

    public FeedbackController(FeedbackService feedbackService, UserService userService) {
        this.feedbackService = feedbackService;
        this.userService = userService;
    }

    @GetMapping
    public String feedbackPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        model.addAttribute("feedbackList", feedbackService.getFeedbackByUser(user));
        return "feedback";
    }

    @PostMapping("/add")
    public String addFeedback(@AuthenticationPrincipal UserDetails userDetails,
                              @RequestParam String content) {
        User user = userService.findByUsername(userDetails.getUsername());
        feedbackService.saveFeedback(content, user);
        return "redirect:/feedback";
    }

    @GetMapping("/edit/{id}")
    public String editFeedbackPage(@PathVariable Long id,
                                   @AuthenticationPrincipal UserDetails userDetails,
                                   Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        Optional<Feedback> feedbackOpt = feedbackService.getFeedbackById(id)
                .filter(f -> f.getUser().getId().equals(user.getId()));
        if (feedbackOpt.isEmpty()) return "redirect:/feedback";
        model.addAttribute("feedback", feedbackOpt.get());
        return "edit-feedback";
    }

    @PostMapping("/edit/{id}")
    public String updateFeedback(@PathVariable Long id,
                                 @RequestParam String content,
                                 @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByUsername(userDetails.getUsername());
        feedbackService.updateFeedback(id, content, user);
        return "redirect:/feedback";
    }
}
