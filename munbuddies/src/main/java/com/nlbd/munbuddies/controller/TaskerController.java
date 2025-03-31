package com.nlbd.munbuddies.controller;

import com.nlbd.munbuddies.db.entity.TblBid;
import com.nlbd.munbuddies.db.entity.TblCategory;
import com.nlbd.munbuddies.db.entity.TblServiceRequest;
import com.nlbd.munbuddies.db.entity.TblTasker;
import com.nlbd.munbuddies.dto.response.BidResponse;
import com.nlbd.munbuddies.dto.response.JobMatchResponse;
import com.nlbd.munbuddies.dto.response.Response;
import com.nlbd.munbuddies.service.ServiceRequestService;
import com.nlbd.munbuddies.service.TaskerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("ALL")
@CrossOrigin(value = {"*"})
public class TaskerController {
    private final TaskerService taskerService;
    private final ServiceRequestService serviceRequestService;

    /**
     * Gets all jobs that match a tasker's skills
     *
     * @param taskerId The ID of the tasker
     * @return JobMatchResponse containing matching jobs
     */
    @GetMapping(value = "/getMatchingJobs", produces = MediaType.APPLICATION_JSON_VALUE)
    public JobMatchResponse getMatchingJobs(@RequestParam long taskerId) {
        return taskerService.getMatchingJobs(taskerId);
    }

    @GetMapping(value = "/getMyPostedJobsAsAServiceTaker", produces = MediaType.APPLICATION_JSON_VALUE)
    public JobMatchResponse getMyPostedJobsAsAServiceTaker(@RequestParam long serviceTakerId) {
        return taskerService.getMyPostedJobsAsAServiceTaker(serviceTakerId);
    }

    /**
     * Submit a proposal/bid on a service request
     * This is an action performed by a Tasker
     *
     * @param taskerId The ID of the tasker submitting the proposal
     * @param serviceRequestId The ID of the service request to bid on
     * @param bidInfo Detailed information about the proposal
     * @param bidAmountType The type of payment (fixed/hourly)
     * @param bidAmount The amount proposed
     * @return BidResponse with the proposal details
     */
    @PostMapping(value = "/submitProposal", produces = MediaType.APPLICATION_JSON_VALUE)
    public BidResponse submitProposal(
            @RequestParam long taskerId,
            @RequestParam long serviceRequestId,
            @RequestParam String bidInfo,
            @RequestParam long bidAmountType,
            @RequestParam float bidAmount) {

        try {
            TblServiceRequest updatedRequest = serviceRequestService.bidOnServiceRequest(
                    serviceRequestId, taskerId, bidInfo, bidAmountType, bidAmount);

            // Get the last bid (the one we just added)
            TblBid addedBid = updatedRequest.getBidList() != null && !updatedRequest.getBidList().isEmpty()
                    ? updatedRequest.getBidList().get(updatedRequest.getBidList().size() - 1)
                    : null;

            if (addedBid == null) {
                return BidResponse.builder()
                        .status(Response.STATUS.ERROR)
                        .statusCode(500)
                        .message("Proposal was created but not found in service request")
                        .build();
            }

            // Convert to response DTO
            BidResponse.BidInfo bidInfoResponse = BidResponse.BidInfo.builder()
                    .id(addedBid.getId())
                    .bidInfo(addedBid.getBidInfo())
                    .bidAmountType(addedBid.getBidAmountType() != null ? addedBid.getBidAmountType().getName() : "")
                    .bidAmount(addedBid.getBidAmount())
                    .taskerId(addedBid.getTasker() != null ? addedBid.getTasker().getId() : null)
                    .taskerName(addedBid.getTasker() != null ? addedBid.getTasker().getFullName() : "")
                    .serviceRequestId(serviceRequestId)
                    .build();

            return BidResponse.builder()
                    .status(Response.STATUS.OK)
                    .statusCode(200)
                    .message("Proposal submitted successfully")
                    .bid(bidInfoResponse)
                    .build();

        } catch (Exception e) {
            return BidResponse.builder()
                    .status(Response.STATUS.ERROR)
                    .statusCode(500)
                    .message("Failed to submit proposal: " + e.getMessage())
                    .build();
        }
    }

    // Existing methods
    @GetMapping(value = "/getTaskerTaskList", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<TblServiceRequest> getTaskerTaskList(@RequestParam String filter,
                                                     @RequestParam String serviceStatus,
                                                     @RequestParam(required = false) Integer offset,
                                                     @RequestParam(required = false) Integer count) {
        return taskerService.getTaskerTaskList(filter, serviceStatus, offset, count);
    }

    // Existing methods
    @GetMapping(value = "/getMyTasksAsTasker", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response getMyTasksAsTasker(@RequestParam long taskerId,
                                             @RequestParam(required = false) Integer offset,
                                             @RequestParam(required = false) Integer count) {
        return taskerService.getMyTasksAsTasker(taskerId, offset, count);
    }

    @PostMapping(value = "/updateTaskerProfile", produces = MediaType.APPLICATION_JSON_VALUE)
    public TblTasker updateTaskerProfile(@RequestParam long taskerId,
                                         @RequestParam String capability,
                                         @RequestParam String workSchedule,
                                         @RequestParam String location,
                                         @RequestParam String imageList,
                                         @RequestParam String videoList,
                                         @RequestParam long serviceCategoryId) {
        return taskerService.updateTaskerProfile(taskerId, capability, workSchedule, location, imageList, videoList,
                new TblCategory(serviceCategoryId, ""));
    }

    @PostMapping(value = "/completeTaskMilestone", produces = MediaType.APPLICATION_JSON_VALUE)
    public TblServiceRequest completeTaskMilestone(@RequestParam long serviceRequestId,
                                                   @RequestParam long milestoneId) {
        return taskerService.completeTaskMilestone(serviceRequestId, milestoneId);
    }

    @PostMapping(value = "/completeTask", produces = MediaType.APPLICATION_JSON_VALUE)
    public TblServiceRequest completeTask(@RequestParam long serviceRequestId) {
        return taskerService.completeTask(serviceRequestId);
    }

    @PostMapping(value = "/rateTasker", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response rateTasker(@RequestParam long serviceRequestId,
                                        @RequestParam float rate,
                                        @RequestParam(required = false) String suggestion) {
        return taskerService.rateTasker(serviceRequestId, rate, suggestion);
    }

    @GetMapping(value = "/getTaskerStat", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response getTaskerStat(@RequestParam long taskerId) {
        return taskerService.getTaskerStat(taskerId);
    }
}