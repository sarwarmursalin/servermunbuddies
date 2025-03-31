//package com.nlbd.munbuddies.controller;
//
//import com.nlbd.munbuddies.db.entity.TblServiceRequest;
//import com.nlbd.munbuddies.service.ServiceTakerService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.MediaType;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@Slf4j
//@SuppressWarnings("ALL")
//@CrossOrigin(value = {"*"})
//public class ServiceTakerController {
//    private final ServiceTakerService serviceTakerService;
//
//    public ServiceTakerController(ServiceTakerService serviceTakerService) {
//        this.serviceTakerService = serviceTakerService;
//    }
//
//    @PostMapping(value = "/createServiceRequest", produces = MediaType.APPLICATION_JSON_VALUE)
//    public TblServiceRequest createServiceRequest(@RequestParam long serviceTakerId,
//                                                  @RequestParam String serviceRequestTitle,
//                                                  @RequestParam String description,
//                                                  @RequestParam long serviceCategoryId) {
//        return serviceTakerService.createServiceRequest(serviceTakerId, serviceRequestTitle, description,
//            serviceCategoryId);
//    }
//
//    @PostMapping(value = "/acceptBid", produces = MediaType.APPLICATION_JSON_VALUE)
//    public TblServiceRequest acceptBid(@RequestParam long serviceRequestId,
//                                       @RequestParam long bidId) {
//        return serviceTakerService.acceptBid(serviceRequestId, bidId);
//    }
//
//    @PostMapping(value = "/rateServiceTaker", produces = MediaType.APPLICATION_JSON_VALUE)
//    public TblServiceRequest rateServiceTaker(@RequestParam long serviceRequestId,
//                                        @RequestParam int rate,
//                                        @RequestParam String comment) {
//        return serviceTakerService.rateServiceTaker(serviceRequestId, rate, comment);
//    }
//}



package com.nlbd.munbuddies.controller;

import com.nlbd.munbuddies.db.entity.TblServiceRequest;
import com.nlbd.munbuddies.dto.response.Response;
import com.nlbd.munbuddies.service.ServiceTakerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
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
                                                  @RequestParam String title,
                                                  @RequestParam String description,
                                                  @RequestParam long serviceCategory,
                                                  @RequestParam long budgetType,
                                                  @RequestParam float budget
    ) {
        return serviceTakerService.createServiceRequest(serviceTakerId, title, description,
                serviceCategory, budgetType, budget);
    }

    @PostMapping(value = "/acceptBid", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response acceptBid(@RequestParam long serviceRequestId,
                              @RequestParam long bidId) {
        return serviceTakerService.acceptBid(serviceRequestId, bidId);
    }

    @PostMapping(value = "/rateServiceTaker", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response rateServiceTaker(@RequestParam long serviceRequestId,
                                       @RequestParam float rate,
                                       @RequestParam(required = false) String comment) {
        return serviceTakerService.rateServiceTaker(serviceRequestId, rate, comment);
    }

    @GetMapping(value = "/getServiceTakerStat", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response getServiceTakerStat(@RequestParam long serviceTakerId) {
        return serviceTakerService.getServiceTakerStat(serviceTakerId);
    }
}