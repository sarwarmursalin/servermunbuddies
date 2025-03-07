package com.nlbd.servermunbuddies.controller;

import com.nlbd.servermunbuddies.db.entity.TblBid;
import com.nlbd.servermunbuddies.db.entity.TblServiceRequest;
import com.nlbd.servermunbuddies.db.entity.TblServiceRequestDetails;
import com.nlbd.servermunbuddies.service.ServiceRequestService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@SuppressWarnings("ALL")
public class ServiceRequestController {
    private final ServiceRequestService serviceRequestService;

    public ServiceRequestController(ServiceRequestService serviceRequestService) {
        this.serviceRequestService = serviceRequestService;
    }

    @GetMapping(value = "/getServiceRequestFeedForTasker", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<TblServiceRequest> getServiceRequestFeedForTasker(@RequestParam String filter,
                                        @RequestParam(required = false) Integer offset,
                                        @RequestParam(required = false) Integer count) {
        return serviceRequestService.getServiceRequestFeedForTasker(filter, offset, count);
    }

    @GetMapping(value = "/getServiceRequestDetails", produces = MediaType.APPLICATION_JSON_VALUE)
    public TblServiceRequestDetails getServiceRequestDetails(@RequestParam long id) {
        return serviceRequestService.getServiceRequestDetails(id);
    }

    @PostMapping(value = "/bidOnServiceRequest", produces = MediaType.APPLICATION_JSON_VALUE)
    public TblServiceRequest bidOnServiceRequest(@RequestParam long serviceRequestId,
                                      @RequestParam long taskerId,
                                      @RequestParam String bidInfo,
                                      @RequestParam long bidAmountType,
                                      @RequestParam float bidAmount) {
        return serviceRequestService.bidOnServiceRequest(serviceRequestId, taskerId, bidInfo, bidAmountType, bidAmount);
    }

    @GetMapping(value = "/getBidList", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<TblBid> getBidList(@RequestParam String serviceRequestId,
                                   @RequestParam(required = false) Integer offset,
                                   @RequestParam(required = false) Integer count) {
        return serviceRequestService.getBidList(serviceRequestId, offset, count);
    }
}
