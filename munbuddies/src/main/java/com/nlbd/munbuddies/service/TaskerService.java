package com.nlbd.munbuddies.service;

import com.nlbd.munbuddies.db.entity.*;
import com.nlbd.munbuddies.db.repository.*;
import com.nlbd.munbuddies.dto.response.JobMatchResponse;
import com.nlbd.munbuddies.dto.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@SuppressWarnings("ALL")
public class TaskerService {
    private final TblServiceRequestRepository tblServiceRequestRepository;
    private final TblTaskerProfileRepository tblTaskerProfileRepository;
    private final TblServiceStatusRepository tblServiceStatusRepository;
    private final TblTaskerRepository tblTaskerRepository;

    public TaskerService(TblServiceRequestRepository tblServiceRequestRepository,
                         TblTaskerProfileRepository tblTaskerProfileRepository,
                         TblServiceStatusRepository tblServiceStatusRepository,
                         TblTaskerRepository tblTaskerRepository) {
        this.tblServiceRequestRepository = tblServiceRequestRepository;
        this.tblTaskerProfileRepository = tblTaskerProfileRepository;
        this.tblServiceStatusRepository = tblServiceStatusRepository;
        this.tblTaskerRepository = tblTaskerRepository;
    }

    /**
     * Gets all jobs that match a tasker's skills
     *
     * @param taskerId The ID of the tasker
     * @return JobMatchResponse containing matching jobs
     */
    public JobMatchResponse getMatchingJobs(Long taskerId) {
        // Verify tasker exists
        TblTasker tasker = tblTaskerRepository.findById(taskerId)
                .orElseThrow(() -> new RuntimeException("Tasker not found with ID: " + taskerId));

        // Get matching jobs
        List<TblServiceRequest> matchingJobs = tblServiceRequestRepository.findMatchingJobsForTasker(taskerId);

        // Map to response objects
        List<JobMatchResponse.JobMatch> jobMatches = matchingJobs.stream()
                .map(job -> JobMatchResponse.JobMatch.builder()
                        .id(job.getId())
                        .title(job.getName())
                        .description(job.getServiceDetails() != null ? job.getServiceDetails().getDetails() : "")
                        .budget(determineBudget(job))
                        .paymentType(determinePaymentType(job))
                        .serviceRequestId(job.getId())
                        .serviceTakerId(job.getServiceRequestCreator() != null ? job.getServiceRequestCreator().getId() : null)
                        .serviceTakerName(job.getServiceRequestCreator() != null ? job.getServiceRequestCreator().getName() : "")
                        .categoryId(job.getServiceCategory() != null ? job.getServiceCategory().getId() : null)
                        .categoryName(job.getServiceCategory() != null ? job.getServiceCategory().getCategory() : "")
                        .imageList(job.getServiceDetails() != null ? job.getServiceDetails().getImageList() : "")
                        .build())
                .collect(Collectors.toList());

        return JobMatchResponse.builder()
                .status(Response.STATUS.OK)
                .statusCode(200)
                .message("Successfully retrieved matching jobs")
                .matches(jobMatches)
                .build();
    }

    /**
     * Determines the budget for a service request based on existing bids
     */
    private String determineBudget(TblServiceRequest job) {
        if (job.getBidList() == null || job.getBidList().isEmpty()) {
            return "Budget not specified";
        }

        // For simplicity, use the first bid as budget indicator
        TblBid firstBid = job.getBidList().get(0);
        return "$" + firstBid.getBidAmount();
    }

    /**
     * Determines if job is Fixed Term or Hourly
     */
    private String determinePaymentType(TblServiceRequest job) {
        if (job.getBidList() == null || job.getBidList().isEmpty()) {
            return "Fixed Term"; // Default
        }

        TblBid firstBid = job.getBidList().get(0);
        if (firstBid.getBidAmountType() != null) {
            return firstBid.getBidAmountType().getName();
        }

        return "Fixed Term"; // Default
    }

    public List<TblServiceRequest> getTaskerTaskList(String filter, String serviceStatus, int offset, int count){
        return tblServiceRequestRepository.findAll();
    }

    public TblTasker updateTaskerProfile(long taskerId, String capability, String workSchedule, String location, String imageList,
                                         String videoList, TblCategory serviceCategory) {
        tblTaskerProfileRepository.save(new TblTaskerProfile());

        return new TblTasker();
    }

    public TblServiceRequest completeTaskMilestone(long serviceRequestId, long milestoneId) {
        return tblServiceRequestRepository.save(new TblServiceRequest());
    }

    public TblServiceRequest completeTask(long serviceRequestId) {
        TblServiceRequest tblServiceRequest = new TblServiceRequest();
        tblServiceRequest.setServiceStatus(tblServiceStatusRepository.getReferenceById(1L));
        return tblServiceRequestRepository.save(tblServiceRequest);
    }

    public TblServiceRequest rateTasker(long serviceRequestId, int rate, String suggestion) {
        TblServiceRequest tblServiceRequest = new TblServiceRequest();
        tblServiceRequest.getServiceDetails().setTaskerRating(rate);
        tblServiceRequest.getServiceDetails().setCompletionCommentForServiceTaker(suggestion);

        return tblServiceRequestRepository.save(tblServiceRequest);
    }
}