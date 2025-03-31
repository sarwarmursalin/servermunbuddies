package com.nlbd.munbuddies.service;

import com.nlbd.munbuddies.db.entity.*;
import com.nlbd.munbuddies.db.repository.*;
import com.nlbd.munbuddies.dto.response.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
@SuppressWarnings("ALL")
public class TaskerService {
    private final TblServiceRequestRepository tblServiceRequestRepository;
    private final TblTaskerProfileRepository tblTaskerProfileRepository;
    private final TblServiceStatusRepository tblServiceStatusRepository;
    private final TblTaskerRepository tblTaskerRepository;
    private final TblServiceRequestProgressRepository serviceRequestProgressRepository;
    private final TblServiceTakerRepository tblServiceTakerRepository;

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

//        HashMap<Long, TblTaskProgressState> serviceRequestProgressHashMap = new HashMap<>();
//        for(TblServiceRequest serviceRequest : matchingJobs){
//            serviceRequestProgressHashMap.put(serviceRequest.getId(), serviceRequestProgressRepository.findByServiceRequestId(serviceRequest.getId()).getCurrentState());
//        }

        // Map to response objects
        List<JobMatchResponse.JobMatch> jobMatches = matchingJobs.stream()
                .map(job -> JobMatchResponse.JobMatch.builder()
                        .id(job.getId())
                        .title(job.getTitle())
                        .description(job.getServiceDetails() != null ? job.getServiceDetails().getDetails() : "")
                        .budget(determineBudget(job))
                        .budgetType(determineBudgetType(job))
//                        .currentTaskProgressState(serviceRequestProgressHashMap.get(job.getId()))
                        .serviceRequestId(job.getId())
                        .serviceTakerId(job.getServiceRequestCreator() != null ? job.getServiceRequestCreator().getId() : null)
                        .serviceTakerName(job.getServiceRequestCreator() != null ? job.getServiceRequestCreator().getFullName() : "")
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

    public JobMatchResponse getMyPostedJobsAsAServiceTaker(Long serviceTakerId) {
        // Verify tasker exists
        TblServiceTaker tasker = tblServiceTakerRepository.findById(serviceTakerId)
                .orElseThrow(() -> new RuntimeException("Service Taker not found with ID: " + serviceTakerId));

        // Get matching jobs
        List<TblServiceRequest> matchingJobs = tblServiceRequestRepository.findMyPostedJobsAsAServiceTaker(serviceTakerId);

//        HashMap<Long, TblTaskProgressState> serviceRequestProgressHashMap = new HashMap<>();
//        for(TblServiceRequest serviceRequest : matchingJobs){
//            serviceRequestProgressHashMap.put(serviceRequest.getId(), serviceRequestProgressRepository.findByServiceRequestId(serviceRequest.getId()).getCurrentState());
//        }

        // Map to response objects
        List<JobMatchResponse.JobMatch> jobMatches = matchingJobs.stream()
                .map(job -> JobMatchResponse.JobMatch.builder()
                        .id(job.getId())
                        .title(job.getTitle())
                        .description(job.getServiceDetails() != null ? job.getServiceDetails().getDetails() : "")
                        .budget(determineBudget(job))
                        .budgetType(determineBudgetType(job))
//                        .currentTaskProgressState(serviceRequestProgressHashMap.get(job.getId()))
                        .serviceRequestId(job.getId())
                        .serviceTakerId(job.getServiceRequestCreator() != null ? job.getServiceRequestCreator().getId() : null)
                        .serviceTakerName(job.getServiceRequestCreator() != null ? job.getServiceRequestCreator().getFullName() : "")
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
        return "$" + job.getBudget();
    }

    /**
     * Determines if job is Fixed Term or Hourly
     */
    private String determineBudgetType(TblServiceRequest job) {
        if (job.getBudgetType() == null || job.getBudgetType().getBudgetType() == null) {
            return "Fixed Term"; // Default
        }

        TblBudgetType budgetType = job.getBudgetType();
        if (budgetType.getBudgetType() != null) {
            return budgetType.getBudgetType();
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

    public Response rateTasker(long serviceRequestId, float rate, String suggestion) {
        TblServiceRequest tblServiceRequest = tblServiceRequestRepository.getReferenceById(serviceRequestId);
        if(tblServiceRequest == null){
            return RatingResponse.error("Could not find service request with id = " + serviceRequestId);
        }
        tblServiceRequest.getServiceDetails().setTaskerRating(rate);
        tblServiceRequest.getServiceDetails().setCompletionCommentForServiceTaker(suggestion);

        tblServiceRequest = tblServiceRequestRepository.save(tblServiceRequest);

        return RatingResponse.builder()
                .serviceRequest(tblServiceRequest)
                .build();
    }

    public Response getMyTasksAsTasker(long taskerId, Integer offset, Integer count) {
        // Verify tasker exists
        try {
            List<TblServiceRequest> serviceRequestList = tblServiceRequestRepository.findServiceRequestWhereIAmChosenTasker(taskerId);

//            HashMap<Long, TblTaskProgressState> serviceRequestProgressHashMap = new HashMap<>();
//            for(TblServiceRequest serviceRequest : serviceRequestList){
//                serviceRequestProgressHashMap.put(serviceRequest.getId(), serviceRequestProgressRepository.findByServiceRequestId(serviceRequest.getId()).getCurrentState());
//            }

            // Map to response objects
            List<JobMatchResponse.JobMatch> jobMatches = serviceRequestList.stream()
                    .map(job -> JobMatchResponse.JobMatch.builder()
                            .id(job.getId())
                            .title(job.getTitle())
                            .description(job.getServiceDetails() != null ? job.getServiceDetails().getDetails() : "")
                            .budget(determineBudget(job))
                            .budgetType(determineBudgetType(job))
//                            .currentTaskProgressState(serviceRequestProgressHashMap.get(job.getId()))
                            .serviceRequestId(job.getId())
                            .serviceTakerId(job.getServiceRequestCreator() != null ? job.getServiceRequestCreator().getId() : null)
                            .serviceTakerName(job.getServiceRequestCreator() != null ? job.getServiceRequestCreator().getFullName() : "")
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
        catch (Exception e){
            e.printStackTrace();
            return Response.error("Could not fetch service requests for tasker");
        }
    }

    public Response getTaskerStat(long id) {
        TblTasker tasker = tblTaskerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tasker not found with ID: " + id));

        try {
            List<TblServiceRequest> serviceRequestList = tblServiceRequestRepository.findServiceRequestWhereIAmChosenTasker(id);

            long completedJobsCount = serviceRequestList.stream().filter(job -> job.getServiceStatus().getServiceStatus().equalsIgnoreCase("completed")).count();
            long notCompletedJobsCount = serviceRequestList.stream().filter(job -> !job.getServiceStatus().getServiceStatus().equalsIgnoreCase("completed")).count();

            return TaskerStatResponse.builder()
                    .postedJobs(serviceRequestList.size())
                    .completedJobs((int)completedJobsCount)
                    .pendingJobs((int)notCompletedJobsCount)
                    .profileRating(tasker.getRatingPointAvg())
                    .build();
        }
        catch (Exception e){
            return ServiceTakerStatResponse.error("Error occured getting service taker statistic");
        }
    }
}