// File: TaskerReviewController.java (new file)
package com.nlbd.munbuddies.controller;

import com.nlbd.munbuddies.dto.response.TaskerRatingResponse;
import com.nlbd.munbuddies.service.TaskerReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("ALL")
@CrossOrigin(value = {"*"})
public class TaskerReviewController {

    private final TaskerReviewService taskerReviewService;

    /**
     * Check if a service request is eligible for review and if a review has already been submitted
     */
    @GetMapping(value = "/checkReviewStatus", produces = MediaType.APPLICATION_JSON_VALUE)
    public TaskerRatingResponse checkReviewStatus(@RequestParam Long serviceRequestId,
                                                  @RequestParam Long userId) {
        return taskerReviewService.checkReviewStatus(serviceRequestId, userId);
    }

    /**
     * Submit a review for a tasker
     */
    @PostMapping(value = "/submitTaskerReview", produces = MediaType.APPLICATION_JSON_VALUE)
    public TaskerRatingResponse submitTaskerReview(@RequestParam Long serviceRequestId,
                                                   @RequestParam float rating,
                                                   @RequestParam(required = false) String comment,
                                                   @RequestParam Long userId) {
        return taskerReviewService.submitTaskerReview(serviceRequestId, rating, comment, userId);
    }
}