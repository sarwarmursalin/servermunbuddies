package com.nlbd.munbuddies.service;

import com.nlbd.munbuddies.db.entity.*;
import com.nlbd.munbuddies.db.repository.*;
import com.nlbd.munbuddies.dto.response.ProgressResponse;
import com.nlbd.munbuddies.dto.response.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProgressService {

    private final TblTaskProgressStateRepository taskProgressStateRepository;
    private final TblServiceRequestProgressRepository serviceRequestProgressRepository;
    private final TblServiceRequestRepository serviceRequestRepository;
    private final TblTaskerRepository taskerRepository;
    private final TblServiceTakerRepository serviceTakerRepository;
    private final TblServiceStatusRepository serviceStatusRepository;
    // Add this line:
    private final TblTaskerReviewStatusRepository taskerReviewStatusRepository;

    /**
     * Initialize database with task progress states
     */
    @Transactional
    public void initializeTaskProgressStates() {
        // Only initialize if no states exist
        if (taskProgressStateRepository.count() == 0) {
            List<TblTaskProgressState> states = List.of(
                    TblTaskProgressState.builder()
                            .stateName("Not Started")
                            .description("This task is not started yet")
                            .stateOrder(1)
                            .updatableByTasker(true)
                            .updatableByServiceTaker(false)
                            .isFinalState(false)
                            .build(),
                    TblTaskProgressState.builder()
                            .stateName("Started")
                            .description("This task is already started")
                            .stateOrder(2)
                            .updatableByTasker(true)
                            .updatableByServiceTaker(false)
                            .isFinalState(false)
                            .build(),
                    TblTaskProgressState.builder()
                            .stateName("Ongoing")
                            .description("This task is now ongoing")
                            .stateOrder(3)
                            .updatableByTasker(true)
                            .updatableByServiceTaker(false)
                            .isFinalState(false)
                            .build(),
                    TblTaskProgressState.builder()
                            .stateName("Submitted for review")
                            .description("This task is submitted for review")
                            .stateOrder(4)
                            .updatableByTasker(true)
                            .updatableByServiceTaker(false)
                            .isFinalState(false)
                            .build(),
                    TblTaskProgressState.builder()
                            .stateName("Submission Approved")
                            .description("This task submission is approved")
                            .stateOrder(5)
                            .updatableByTasker(false)
                            .updatableByServiceTaker(true)
                            .isFinalState(false)
                            .build(),
                    TblTaskProgressState.builder()
                            .stateName("Payment Done")
                            .description("Payment to the tasker is done")
                            .stateOrder(6)
                            .updatableByTasker(false)
                            .updatableByServiceTaker(true)
                            .isFinalState(false)
                            .build(),
                    TblTaskProgressState.builder()
                            .stateName("Task Completed")
                            .description("This task is completed")
                            .stateOrder(7)
                            .updatableByTasker(false)
                            .updatableByServiceTaker(false)
                            .isFinalState(true)
                            .build()
            );

            taskProgressStateRepository.saveAll(states);
            log.info("Task progress states initialized");
        }
    }

    /**
     * Create initial progress entry when a bid is accepted
     */
    @Transactional
    public void initializeTaskProgress(TblServiceRequest serviceRequest) {
        // Get the "Not Started" state
        TblTaskProgressState notStartedState = taskProgressStateRepository.findByStateName("Not Started");
        if (notStartedState == null) {
            initializeTaskProgressStates();
            notStartedState = taskProgressStateRepository.findByStateName("Not Started");
        }

        // Check if progress already exists
        TblServiceRequestProgress existingProgress = serviceRequestProgressRepository
                .findByServiceRequestId(serviceRequest.getId());

        if (existingProgress == null) {
            // Create new progress record
            TblServiceRequestProgress progress = TblServiceRequestProgress.builder()
                    .serviceRequest(serviceRequest)
                    .currentState(notStartedState)
                    .lastUpdated(LocalDateTime.now())
                    // Initially updated by service taker who accepted the bid
                    .updatedByUserId(serviceRequest.getServiceRequestCreator().getUserId())
                    .isTaskerUpdater(false)
                    .build();

            serviceRequestProgressRepository.save(progress);
            log.info("Task progress initialized for service request ID: {}", serviceRequest.getId());
        }
    }

    /**
     * Get the current progress state for a service request
     */
    public ProgressResponse getProgressStatus(Long serviceRequestId, Long userId) {
        try {
            // Verify service request exists
            TblServiceRequest serviceRequest = serviceRequestRepository.findById(serviceRequestId)
                    .orElseThrow(() -> new RuntimeException("Service request not found with ID: " + serviceRequestId));

            // Determine if the user is a tasker or service taker
            boolean isTasker = taskerRepository.findByUserId(userId) != null;
            boolean isServiceTaker = serviceTakerRepository.findByUserId(userId) != null;

            if (!isTasker && !isServiceTaker) {
                return ProgressResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(403)
                        .message("User is neither a tasker nor a service taker")
                        .build();
            }

            // Get current progress
            TblServiceRequestProgress progress = serviceRequestProgressRepository.findByServiceRequestId(serviceRequestId);

            // If no progress exists yet, initialize it
            if (progress == null) {
                initializeTaskProgress(serviceRequest);
                progress = serviceRequestProgressRepository.findByServiceRequestId(serviceRequestId);
            }

            // Create a final copy to use in lambda
            final TblServiceRequestProgress finalProgress = progress;

            // Get all possible states
            List<TblTaskProgressState> allStates = taskProgressStateRepository.findAllOrderByStateOrder();

            // Build state info for response
            List<ProgressResponse.ProgressState> progressStates = allStates.stream()
                    .map(state -> {
                        boolean isCurrentState = finalProgress.getCurrentState().getId().equals(state.getId());
                        boolean canUpdate = isTasker ? state.getUpdatableByTasker() : state.getUpdatableByServiceTaker();

                        // Only allow updating to the next state
                        if (canUpdate && !isCurrentState) {
                            // If not current state, only allow updating to the next state in sequence
                            canUpdate = state.getStateOrder() == finalProgress.getCurrentState().getStateOrder() + 1;
                        }

                        return ProgressResponse.ProgressState.builder()
                                .id(state.getId())
                                .name(state.getStateName())
                                .description(state.getDescription())
                                .order(state.getStateOrder())
                                .isCurrentState(isCurrentState)
                                .isCompleted(state.getStateOrder() <= finalProgress.getCurrentState().getStateOrder())
                                .canUpdate(canUpdate && !isCurrentState)
                                .isFinalState(state.getIsFinalState())
                                .build();
                    })
                    .collect(Collectors.toList());

            // Check if the task is completed and eligible for review
            boolean isCompleted = progress.getCurrentState().getStateName().equals("Task Completed");
            boolean canReview = false;
            boolean hasReviewed = false;

            if (isCompleted && isServiceTaker) {
                // Check if the user is the service taker who created the request
                TblServiceTaker serviceTaker = serviceTakerRepository.findByUserId(userId);
                boolean isRequestCreator = serviceRequest.getServiceRequestCreator().getId().equals(serviceTaker.getId());

                if (isRequestCreator) {
                    // Check if a review has already been submitted
                    TblTaskerReviewStatus reviewStatus = taskerReviewStatusRepository.findByServiceRequestId(serviceRequestId);
                    if (reviewStatus == null || !reviewStatus.isReviewSubmitted()) {
                        canReview = true;
                    } else {
                        hasReviewed = true;
                    }
                }
            }


            return ProgressResponse.builder()
                    .status(Response.STATUS.OK)
                    .statusCode(200)
                    .message("Progress status retrieved successfully")
                    .serviceRequest(serviceRequest)
                    .progressStates(progressStates)
                    .currentState(progress.getCurrentState().getStateName())
                    .currentStateOrder(progress.getCurrentState().getStateOrder())
                    .lastUpdated(progress.getLastUpdated())
                    .canReviewTasker(canReview)
                    .hasReviewedTasker(hasReviewed)
                    .build();

        } catch (Exception e) {
            log.error("Error getting progress status: {}", e.getMessage(), e);
            return ProgressResponse.builder()
                    .status(Response.STATUS.ERROR)
                    .statusCode(500)
                    .message("Failed to get progress status: " + e.getMessage())
                    .build();
        }
    }

    /**
     * Update the progress state for a service request
     */
    @Transactional
    public ProgressResponse updateProgressStatus(Long serviceRequestId, Long stateId, Long userId) {
        try {
            // Verify service request exists
            TblServiceRequest serviceRequest = serviceRequestRepository.findById(serviceRequestId)
                    .orElseThrow(() -> new RuntimeException("Service request not found with ID: " + serviceRequestId));

            // Verify state exists
            TblTaskProgressState newState = taskProgressStateRepository.findById(stateId)
                    .orElseThrow(() -> new RuntimeException("Task progress state not found with ID: " + stateId));

            // Determine if the user is a tasker or service taker
            TblTasker tasker = taskerRepository.findByUserId(userId);
            TblServiceTaker serviceTaker = serviceTakerRepository.findByUserId(userId);

            boolean isTasker = tasker != null;
            boolean isServiceTaker = serviceTaker != null;

            if (!isTasker && !isServiceTaker) {
                return ProgressResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(403)
                        .message("User is neither a tasker nor a service taker")
                        .build();
            }

            // Check if user has permission to update to this state
            if (isTasker && !newState.getUpdatableByTasker()) {
                return ProgressResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(403)
                        .message("Taskers cannot update to this state")
                        .build();
            }

            if (isServiceTaker && !newState.getUpdatableByServiceTaker()) {
                return ProgressResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(403)
                        .message("Service takers cannot update to this state")
                        .build();
            }

            // Get current progress
            TblServiceRequestProgress progress = serviceRequestProgressRepository.findByServiceRequestId(serviceRequestId);

            // If no progress exists yet, initialize it
            if (progress == null) {
                initializeTaskProgress(serviceRequest);
                progress = serviceRequestProgressRepository.findByServiceRequestId(serviceRequestId);
            }

            // Check if trying to update to a valid next state
            if (newState.getStateOrder() != progress.getCurrentState().getStateOrder() + 1) {
                return ProgressResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(400)
                        .message("Cannot skip states; must update to the next state in sequence")
                        .build();
            }

            // Update progress
            progress.setCurrentState(newState);
            progress.setLastUpdated(LocalDateTime.now());
            progress.setUpdatedByUserId(userId);
            progress.setIsTaskerUpdater(isTasker);

            serviceRequestProgressRepository.save(progress);

            // Special handling for final state
            if (newState.getStateName().equals("Payment Done")) {
                // Auto transition to Task Completed
                TblTaskProgressState completedState = taskProgressStateRepository.findByStateName("Task Completed");

                progress.setCurrentState(completedState);
                progress.setLastUpdated(LocalDateTime.now());
                serviceRequestProgressRepository.save(progress);

                // Update service request status to COMPLETED if we have such a status
                TblServiceStatus completedStatus = null;
                try {
                    // Try to find a COMPLETED status, assuming it exists
                    completedStatus = serviceStatusRepository.findAll().stream()
                            .filter(status -> status.getServiceStatus().equalsIgnoreCase("COMPLETED"))
                            .findFirst()
                            .orElse(null);
                } catch (Exception ignored) {}

                if (completedStatus != null) {
                    serviceRequest.setServiceStatus(completedStatus);
                    serviceRequestRepository.save(serviceRequest);
                }
            }

            // Return updated status
            return getProgressStatus(serviceRequestId, userId);

        } catch (Exception e) {
            log.error("Error updating progress status: {}", e.getMessage(), e);
            return ProgressResponse.builder()
                    .status(Response.STATUS.ERROR)
                    .statusCode(500)
                    .message("Failed to update progress status: " + e.getMessage())
                    .build();
        }
    }
}