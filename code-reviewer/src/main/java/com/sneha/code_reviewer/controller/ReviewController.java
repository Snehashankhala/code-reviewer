package com.sneha.code_reviewer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sneha.code_reviewer.model.Review;
import com.sneha.code_reviewer.repository.ReviewRepository;
import com.sneha.code_reviewer.service.ClaudeService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ReviewController {

    @Autowired
    private ClaudeService claudeService;

    @Autowired
    private ReviewRepository reviewRepository;

    @PostMapping("/review")
    public Review reviewCode(@RequestBody Review request) {

        String feedback = claudeService.reviewCode(
            request.getCode(),
            request.getLanguage()
        );

        Review review = new Review();
        review.setCode(request.getCode());
        review.setLanguage(request.getLanguage());
        review.setFeedback(feedback);
        review.setScore(0);

        return reviewRepository.save(review);
    }
}