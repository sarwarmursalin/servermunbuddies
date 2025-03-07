package com.nlbd.servermunbuddies.service;

import com.nlbd.servermunbuddies.db.entity.TblBid;
import com.nlbd.servermunbuddies.db.entity.TblServiceRequest;
import com.nlbd.servermunbuddies.db.entity.TblServiceRequestDetails;
import com.nlbd.servermunbuddies.db.repository.*;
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

    public ServiceRequestService(TblServiceRequestRepository tblServiceRequestRepository,
                                 TblServiceRequestDetailsRepository tblServiceRequestDetailsRepository,
                                 TblBidRepository tblBidRepository,
                                 TblBidAmountTypeRepository tblBidAmountTypeRepository,
                                 TblServiceMilestoneRepository tblServiceMilestoneRepository,
                                 TblServiceStatusRepository tblServiceStatusRepository) {
        this.tblServiceRequestRepository = tblServiceRequestRepository;
        this.tblServiceRequestDetailsRepository = tblServiceRequestDetailsRepository;
        this.tblBidRepository = tblBidRepository;
        this.tblBidAmountTypeRepository = tblBidAmountTypeRepository;
        this.tblServiceMilestoneRepository = tblServiceMilestoneRepository;
        this.tblServiceStatusRepository = tblServiceStatusRepository;
    }

    public List<TblServiceRequest> getServiceRequestFeedForTasker(String filter, int offset, int count){
        return tblServiceRequestRepository.findAll();
    }

    public TblServiceRequestDetails getServiceRequestDetails(long id){
        return tblServiceRequestDetailsRepository.getReferenceById(id);
    }

    public TblServiceRequest bidOnServiceRequest(long serviceRequestId, long taskerId, String bidInfo, long bidAmountType,
                                                 float bidAmount) {

        return tblServiceRequestRepository.getReferenceById(serviceRequestId);
    }

    public List<TblBid> getBidList(String serviceRequestId, Integer offset, Integer count) {
        return null;
    }
}
