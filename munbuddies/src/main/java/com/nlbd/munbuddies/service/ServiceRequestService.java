package com.nlbd.munbuddies.service;

import com.nlbd.munbuddies.db.entity.*;
import com.nlbd.munbuddies.db.repository.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@SuppressWarnings("ALL")
public class ServiceRequestService {
    private final TblServiceRequestRepository tblServiceRequestRepository;
    private final TblServiceRequestDetailsRepository tblServiceRequestDetailsRepository;
    private final TblBidRepository tblBidRepository;
    private final TblBidAmountTypeRepository tblBidAmountTypeRepository;
    private final TblServiceMilestoneRepository tblServiceMilestoneRepository;
    private final TblServiceStatusRepository tblServiceStatusRepository;
    private final TblTaskerRepository tblTaskerRepository;

    public ServiceRequestService(TblServiceRequestRepository tblServiceRequestRepository,
                                 TblServiceRequestDetailsRepository tblServiceRequestDetailsRepository,
                                 TblBidRepository tblBidRepository,
                                 TblBidAmountTypeRepository tblBidAmountTypeRepository,
                                 TblServiceMilestoneRepository tblServiceMilestoneRepository,
                                 TblServiceStatusRepository tblServiceStatusRepository,
                                 TblTaskerRepository tblTaskerRepository) {
        this.tblServiceRequestRepository = tblServiceRequestRepository;
        this.tblServiceRequestDetailsRepository = tblServiceRequestDetailsRepository;
        this.tblBidRepository = tblBidRepository;
        this.tblBidAmountTypeRepository = tblBidAmountTypeRepository;
        this.tblServiceMilestoneRepository = tblServiceMilestoneRepository;
        this.tblServiceStatusRepository = tblServiceStatusRepository;
        this.tblTaskerRepository = tblTaskerRepository;
    }

    public List<TblServiceRequest> getServiceRequestFeedForTasker(String filter, Integer offset, Integer count){
        return tblServiceRequestRepository.findAll();
    }

    public TblServiceRequestDetails getServiceRequestDetails(long id){
        return tblServiceRequestDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service request details not found with ID: " + id));
    }

    /**
     * Submit a bid/proposal on a service request
     *
     * @param serviceRequestId The ID of the service request
     * @param taskerId The ID of the tasker submitting the bid
     * @param bidInfo Additional information about the bid/proposal
     * @param bidAmountTypeId The ID of the bid amount type (fixed/hourly)
     * @param bidAmount The amount of the bid
     * @return The updated service request with the new bid
     */
    public TblServiceRequest bidOnServiceRequest(long serviceRequestId, long taskerId, String bidInfo,
                                                 long bidAmountTypeId, float bidAmount) {
        try {
            // Get the service request
            TblServiceRequest serviceRequest = tblServiceRequestRepository.findById(serviceRequestId)
                    .orElseThrow(() -> new RuntimeException("Service request not found with ID: " + serviceRequestId));

            // Get the tasker
            TblTasker tasker = tblTaskerRepository.findById(taskerId)
                    .orElseThrow(() -> new RuntimeException("Tasker not found with ID: " + taskerId));

            // Get the bid amount type
            TblBidAmountType bidAmountType = tblBidAmountTypeRepository.findById(bidAmountTypeId)
                    .orElseThrow(() -> new RuntimeException("Bid amount type not found with ID: " + bidAmountTypeId));

            // Create the bid
            TblBid bid = new TblBid();
            bid.setBidInfo(bidInfo);
            bid.setBidAmountType(bidAmountType);
            bid.setBidAmount(bidAmount);
            bid.setTasker(tasker);

            // Save the bid
            bid = tblBidRepository.save(bid);

            // Add bid to service request
            if (serviceRequest.getBidList() == null) {
                serviceRequest.setBidList(List.of(bid));
            } else {
                serviceRequest.getBidList().add(bid);
            }

            // Save and return the updated service request
            return tblServiceRequestRepository.save(serviceRequest);
        } catch (Exception e) {
            log.error("Error submitting bid: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to submit bid: " + e.getMessage());
        }
    }

    public List<TblBid> getBidList(String serviceRequestId, Integer offset, Integer count) {
        try {
            Long requestId = Long.parseLong(serviceRequestId);
            TblServiceRequest serviceRequest = tblServiceRequestRepository.findById(requestId)
                    .orElseThrow(() -> new RuntimeException("Service request not found with ID: " + requestId));

            List<TblBid> bids = serviceRequest.getBidList();

            // Apply pagination if provided
            if (offset != null && count != null && offset >= 0 && count > 0 && bids != null) {
                int endIndex = Math.min(offset + count, bids.size());
                if (offset < bids.size()) {
                    return bids.subList(offset, endIndex);
                }
            }

            return bids;
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid service request ID: " + serviceRequestId);
        } catch (Exception e) {
            log.error("Error getting bid list: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to get bid list: " + e.getMessage());
        }
    }
}