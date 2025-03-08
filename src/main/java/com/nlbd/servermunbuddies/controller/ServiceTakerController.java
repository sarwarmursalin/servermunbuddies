package com.nlbd.servermunbuddies.controller;

import com.nlbd.servermunbuddies.db.entity.TblServiceRequest;
import com.nlbd.servermunbuddies.service.ServiceTakerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("ALL")
@CrossOrigin(value = {"*"})
public class ServiceTakerController {
    private final ServiceTakerService serviceTakerService;

    public ServiceTakerController(ServiceTakerService serviceTakerService) {
        this.serviceTakerService = serviceTakerService;
    }

    @PostMapping(value = "/createServiceRequest", produces = MediaType.APPLICATION_JSON_VALUE)
    public TblServiceRequest createServiceRequest(@RequestParam long serviceTakerId,
                                                  @RequestParam String serviceRequestTitle,
                                                  @RequestParam String description,
                                                  @RequestParam long serviceCategoryId,
                                                  @RequestParam String imageList,
                                                  @RequestParam String videoList,
                                                  @RequestParam String serviceMilestoneList) {
        return serviceTakerService.createServiceRequest(serviceTakerId, serviceRequestTitle, description,
            serviceCategoryId, imageList, videoList, serviceMilestoneList);
    }

    @PostMapping(value = "/acceptBid", produces = MediaType.APPLICATION_JSON_VALUE)
    public TblServiceRequest acceptBid(@RequestParam long serviceRequestId,
                                       @RequestParam long bidId) {
        return serviceTakerService.acceptBid(serviceRequestId, bidId);
    }

    @PostMapping(value = "/rateServiceTaker", produces = MediaType.APPLICATION_JSON_VALUE)
    public TblServiceRequest rateServiceTaker(@RequestParam long serviceRequestId,
                                        @RequestParam int rate,
                                        @RequestParam String comment) {
        return serviceTakerService.rateServiceTaker(serviceRequestId, rate, comment);
    }
}
