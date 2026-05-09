package com.jforce.feedback.controller;

import com.jforce.feedback.model.Feedback;
import com.jforce.feedback.service.FeedbackService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final FeedbackService feedbackService;

    public AdminController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("feedbackList", feedbackService.getAllFeedback());
        return "admin-dashboard";
    }

    @GetMapping("/feedback/view/{id}")
    public String viewFeedback(@PathVariable Long id, Model model) {
        Optional<Feedback> feedbackOpt = feedbackService.getFeedbackById(id);
        if (feedbackOpt.isEmpty()) return "redirect:/admin/dashboard";
        model.addAttribute("feedback", feedbackOpt.get());
        return "admin-view-feedback";
    }

    @GetMapping("/feedback/edit/{id}")
    public String editFeedbackPage(@PathVariable Long id, Model model) {
        Optional<Feedback> feedbackOpt = feedbackService.getFeedbackById(id);
        if (feedbackOpt.isEmpty()) return "redirect:/admin/dashboard";
        model.addAttribute("feedback", feedbackOpt.get());
        return "admin-edit-feedback";
    }

    @PostMapping("/feedback/edit/{id}")
    public String updateFeedback(@PathVariable Long id, @RequestParam String content) {
        feedbackService.adminUpdateFeedback(id, content);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/feedback/delete/{id}")
    public String deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
        return "redirect:/admin/dashboard";
    }
}
