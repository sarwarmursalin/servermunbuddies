// File: TaskerReviewService.java (new file)
package com.nlbd.munbuddies.service;

import com.nlbd.munbuddies.db.entity.*;
import com.nlbd.munbuddies.db.repository.*;
import com.nlbd.munbuddies.dto.response.Response;
import com.nlbd.munbuddies.dto.response.TaskerRatingResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class TaskerReviewService {

    private final TblServiceRequestRepository serviceRequestRepository;
    private final TblServiceRequestDetailsRepository serviceRequestDetailsRepository;
    private final TblTaskerReviewStatusRepository taskerReviewStatusRepository;
    private final TblServiceTakerRepository serviceTakerRepository;
    private final TblTaskerRepository taskerRepository;
    private final TblServiceRequestProgressRepository serviceRequestProgressRepository;
    private final TblTaskProgressStateRepository taskProgressStateRepository;

    /**
     * Check if a service request is eligible for review
     */
    public TaskerRatingResponse checkReviewStatus(Long serviceRequestId, Long userId) {
        try {
            // Verify service request exists
            TblServiceRequest serviceRequest = serviceRequestRepository.findById(serviceRequestId)
                    .orElseThrow(() -> new RuntimeException("Service request not found with ID: " + serviceRequestId));

            // Verify user is the service taker
            TblServiceTaker serviceTaker = serviceTakerRepository.findByUserId(userId);
            if (serviceTaker == null || !serviceRequest.getServiceRequestCreator().getId().equals(serviceTaker.getId())) {
                return TaskerRatingResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(403)
                        .message("Only the service taker who created this request can review the tasker")
                        .isReviewSubmitted(false)
                        .build();
            }

            // Check if task is completed
            TblServiceRequestProgress progress = serviceRequestProgressRepository.findByServiceRequestId(serviceRequestId);
            if (progress == null) {
                return TaskerRatingResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(400)
                        .message("Task progress not found")
                        .isReviewSubmitted(false)
                        .build();
            }

            // Get the "Task Completed" state
            TblTaskProgressState completedState = taskProgressStateRepository.findByStateName("Task Completed");
            if (completedState == null) {
                return TaskerRatingResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(500)
                        .message("Task Completed state not found")
                        .isReviewSubmitted(false)
                        .build();
            }

            // Check if task is completed
            boolean isCompleted = progress.getCurrentState().getId().equals(completedState.getId());
            if (!isCompleted) {
                return TaskerRatingResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(400)
                        .message("Task is not yet completed. Review can only be submitted after task completion")
                        .isReviewSubmitted(false)
                        .build();
            }

            // Check if review already exists
            TblTaskerReviewStatus reviewStatus = taskerReviewStatusRepository.findByServiceRequestId(serviceRequestId);
            if (reviewStatus != null && reviewStatus.isReviewSubmitted()) {
                return TaskerRatingResponse.builder()
                        .status(Response.STATUS.OK)
                        .statusCode(200)
                        .message("Review already submitted")
                        .serviceRequestId(serviceRequestId)
                        .rating(reviewStatus.getRating())
                        .comment(reviewStatus.getReviewComment())
                        .reviewedAt(reviewStatus.getReviewedAt())
                        .isReviewSubmitted(true)
                        .build();
            }

            // Review not submitted yet, but eligible
            return TaskerRatingResponse.builder()
                    .status(Response.STATUS.OK)
                    .statusCode(200)
                    .message("Task is eligible for review")
                    .serviceRequestId(serviceRequestId)
                    .isReviewSubmitted(false)
                    .build();

        } catch (Exception e) {
            log.error("Error checking review status: {}", e.getMessage(), e);
            return TaskerRatingResponse.builder()
                    .status(Response.STATUS.ERROR)
                    .statusCode(500)
                    .message("Failed to check review status: " + e.getMessage())
                    .isReviewSubmitted(false)
                    .build();
        }
    }

    /**
     * Submit a review for a tasker
     */
    @Transactional
    public TaskerRatingResponse submitTaskerReview(Long serviceRequestId, float rating, String comment, Long userId) {
        try {
            // Check if eligible for review
            TaskerRatingResponse eligibilityCheck = checkReviewStatus(serviceRequestId, userId);
            if (eligibilityCheck.getStatus() == Response.STATUS.ERROR) {
                return eligibilityCheck;
            }

            // If already reviewed, return that response
            if (eligibilityCheck.isReviewSubmitted()) {
                return eligibilityCheck;
            }

            // Validate rating value
            if (rating < 0 || rating > 5) {
                return TaskerRatingResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(400)
                        .message("Rating must be between 0 and 5")
                        .isReviewSubmitted(false)
                        .build();
            }

            // Get service request
            TblServiceRequest serviceRequest = serviceRequestRepository.findById(serviceRequestId)
                    .orElseThrow(() -> new RuntimeException("Service request not found with ID: " + serviceRequestId));

            // Create or update review status
            TblTaskerReviewStatus reviewStatus = taskerReviewStatusRepository.findByServiceRequestId(serviceRequestId);
            if (reviewStatus == null) {
                reviewStatus = TblTaskerReviewStatus.builder()
                        .serviceRequest(serviceRequest)
                        .reviewSubmitted(true)
                        .rating(rating)
                        .reviewComment(comment)
                        .reviewedAt(LocalDateTime.now())
                        .reviewedByUserId(userId)
                        .build();
            } else {
                reviewStatus.setReviewSubmitted(true);
                reviewStatus.setRating(rating);
                reviewStatus.setReviewComment(comment);
                reviewStatus.setReviewedAt(LocalDateTime.now());
                reviewStatus.setReviewedByUserId(userId);
            }

            taskerReviewStatusRepository.save(reviewStatus);

            // Update service request details
            TblServiceRequestDetails details = serviceRequest.getServiceDetails();
            if (details != null) {
                details.setTaskerRating(rating);
                details.setCompletionCommentForTasker(comment);
                serviceRequestDetailsRepository.save(details);
            }

            // Update tasker's average rating
            updateTaskerAverageRating(serviceRequest.getChoosenTasker().getId());

            return TaskerRatingResponse.builder()
                    .status(Response.STATUS.OK)
                    .statusCode(200)
                    .message("Review submitted successfully")
                    .serviceRequestId(serviceRequestId)
                    .rating(rating)
                    .comment(comment)
                    .reviewedAt(LocalDateTime.now())
                    .isReviewSubmitted(true)
                    .build();

        } catch (Exception e) {
            log.error("Error submitting tasker review: {}", e.getMessage(), e);
            return TaskerRatingResponse.builder()
                    .status(Response.STATUS.ERROR)
                    .statusCode(500)
                    .message("Failed to submit review: " + e.getMessage())
                    .isReviewSubmitted(false)
                    .build();
        }
    }

    /**
     * Update a tasker's average rating
     */
    private void updateTaskerAverageRating(Long taskerId) {
        try {
            TblTasker tasker = taskerRepository.findById(taskerId)
                    .orElseThrow(() -> new RuntimeException("Tasker not found with ID: " + taskerId));

            // Find all service requests for this tasker with ratings
            List<TblServiceRequest> completedRequests = serviceRequestRepository.findByChoosenTaskerId(taskerId);

            // Calculate average rating
            double totalRating = 0;
            int ratedRequestCount = 0;

            for (TblServiceRequest request : completedRequests) {
                if (request.getServiceDetails() != null && request.getServiceDetails().getTaskerRating() > 0) {
                    totalRating += request.getServiceDetails().getTaskerRating();
                    ratedRequestCount++;
                }
            }

            // Update tasker's average rating
            if (ratedRequestCount > 0) {
                double averageRating = totalRating / ratedRequestCount;
                tasker.setRatingPointAvg(averageRating);
                taskerRepository.save(tasker);
            }

        } catch (Exception e) {
            log.error("Error updating tasker average rating: {}", e.getMessage(), e);
            // Don't throw exception, just log it to avoid disrupting the review process
        }
    }
}