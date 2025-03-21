package com.nlbd.munbuddies.controller;

import com.nlbd.munbuddies.db.entity.TblCategory;
import com.nlbd.munbuddies.db.entity.TblServiceRequest;
import com.nlbd.munbuddies.db.entity.TblTasker;
import com.nlbd.munbuddies.dto.response.JobMatchResponse;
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

    @GetMapping(value = "/getTaskerTaskList", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<TblServiceRequest> getTaskerTaskList(@RequestParam String filter,
                                                     @RequestParam String serviceStatus,
                                                     @RequestParam(required = false) Integer offset,
                                                     @RequestParam(required = false) Integer count) {
        return taskerService.getTaskerTaskList(filter, serviceStatus, offset, count);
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
    public TblServiceRequest rateTasker(@RequestParam long serviceRequestId,
                                        @RequestParam int rate,
                                        @RequestParam String suggestion) {
        return taskerService.rateTasker(serviceRequestId, rate, suggestion);
    }
}