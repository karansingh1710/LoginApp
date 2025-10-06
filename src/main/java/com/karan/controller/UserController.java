package com.karan.controller;

import com.karan.dao.Feedback;
import com.karan.dao.User;
import com.karan.repo.FeedbackRepo;
import com.karan.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserRepo userRepository;

    @Autowired
    private FeedbackRepo feedbackRepository;

    private User loggedInUser; // Temporary simple session tracking (for demo purpose)

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@ModelAttribute User user, Model model) {
        if (userRepository.findByEmail(user.getEmail()) != null) {
            model.addAttribute("error", "Email already registered!");
            return "signup";
        }
        userRepository.save(user);
        model.addAttribute("success", "Registration successful! You can now login.");
        model.addAttribute("user", new User());
        return "signup";
    }

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute User user, Model model) {
        User existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser == null) {
            model.addAttribute("error", "User not found! Please sign up first.");
            return "login";
        }

        if (!existingUser.getPassword().equals(user.getPassword())) {
            model.addAttribute("error", "Incorrect password! Please try again.");
            return "login";
        }

        loggedInUser = existingUser;
        model.addAttribute("username", existingUser.getUsername());
        return "welcome";
    }

    @GetMapping("/feedback")
    public String showFeedbackForm(Model model) {
        if (loggedInUser == null) return "redirect:/login";

        Feedback feedback = feedbackRepository.findByUser(loggedInUser);
        if (feedback == null) feedback = new Feedback();

        model.addAttribute("feedback", feedback);
        model.addAttribute("username", loggedInUser.getUsername());
        return "feedback";
    }

    @PostMapping("/feedback")
    public String submitFeedback(@ModelAttribute Feedback feedback, Model model) {
        if (loggedInUser == null) return "redirect:/login";

        Feedback existingFeedback = feedbackRepository.findByUser(loggedInUser);
        if (existingFeedback != null) {
            existingFeedback.setComments(feedback.getComments());
            feedbackRepository.save(existingFeedback);
            model.addAttribute("message", "Feedback updated successfully!");
        } else {
            feedback.setUser(loggedInUser);
            feedbackRepository.save(feedback);
            model.addAttribute("message", "Feedback submitted successfully!");
        }

        model.addAttribute("feedback", feedbackRepository.findByUser(loggedInUser));
        model.addAttribute("username", loggedInUser.getUsername());
        return "view-feedback";
    }

    @GetMapping("/view-feedback")
    public String viewFeedback(Model model) {
        if (loggedInUser == null) return "redirect:/login";

        Feedback feedback = feedbackRepository.findByUser(loggedInUser);
        model.addAttribute("feedback", feedback);
        model.addAttribute("username", loggedInUser.getUsername());
        return "view-feedback";
    }

    @GetMapping("/logout")
    public String logout() {
        loggedInUser = null;
        return "redirect:/login";
    }
}
