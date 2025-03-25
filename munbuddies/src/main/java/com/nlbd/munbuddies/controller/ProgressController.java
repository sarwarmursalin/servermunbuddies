package com.nlbd.munbuddies.controller;

import com.nlbd.munbuddies.dto.response.ProgressResponse;
import com.nlbd.munbuddies.service.ProgressService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("ALL")
@CrossOrigin(value = {"*"})
public class ProgressController {

    private final ProgressService progressService;

    /**
     * Get the current progress status of a service request
     *
     * @param serviceRequestId The ID of the service request
     * @param userId The ID of the user (tasker or service taker) making the request
     * @return ProgressResponse containing all progress states and current state
     */
    @GetMapping(value = "/getProgressStatus", produces = MediaType.APPLICATION_JSON_VALUE)
    public ProgressResponse getProgressStatus(@RequestParam Long serviceRequestId,
                                              @RequestParam Long userId) {
        return progressService.getProgressStatus(serviceRequestId, userId);
    }

    /**
     * Update the progress status of a service request
     *
     * @param serviceRequestId The ID of the service request
     * @param stateId The ID of the state to update to
     * @param userId The ID of the user (tasker or service taker) making the update
     * @return ProgressResponse containing updated progress status
     */
    @PostMapping(value = "/updateProgressStatus", produces = MediaType.APPLICATION_JSON_VALUE)
    public ProgressResponse updateProgressStatus(@RequestParam Long serviceRequestId,
                                                 @RequestParam Long stateId,
                                                 @RequestParam Long userId) {
        return progressService.updateProgressStatus(serviceRequestId, stateId, userId);
    }
}