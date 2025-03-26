package com.nlbd.munbuddies.controller;

import com.nlbd.munbuddies.db.entity.TblBid;
import com.nlbd.munbuddies.db.entity.TblServiceRequest;
import com.nlbd.munbuddies.db.entity.TblServiceRequestDetails;
import com.nlbd.munbuddies.dto.response.Response;
import com.nlbd.munbuddies.service.ServiceRequestService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@SuppressWarnings("ALL")
@CrossOrigin(value = {"*"})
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

    /**
     * Get the list of bids for a specific service request
     *
     * @param serviceRequestId The ID of the service request
     * @param offset Pagination offset
     * @param count Pagination count
     * @return List of bids
     */
    @GetMapping(value = "/getBidList", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<TblBid> getBidList(@RequestParam String serviceRequestId,
                                   @RequestParam(required = false) Integer offset,
                                   @RequestParam(required = false) Integer count) {
        return serviceRequestService.getBidList(serviceRequestId, offset, count);
    }

    @GetMapping(value = "/getServiceCategories", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response getServiceCategories() {
        return serviceRequestService.getServiceCategories();
    }
}
