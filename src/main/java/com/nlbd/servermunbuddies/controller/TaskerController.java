package com.nlbd.servermunbuddies.controller;

import com.nlbd.servermunbuddies.db.entity.TblCategory;
import com.nlbd.servermunbuddies.db.entity.TblServiceRequest;
import com.nlbd.servermunbuddies.db.entity.TblTasker;
import com.nlbd.servermunbuddies.service.TaskerService;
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
}
