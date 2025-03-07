package com.nlbd.servermunbuddies.service;

import com.nlbd.servermunbuddies.db.entity.TblServiceRequest;
import com.nlbd.servermunbuddies.db.repository.TblServiceRequestRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@SuppressWarnings("ALL")
public class ServiceTakerService {
    private final TblServiceRequestRepository tblServiceRequestRepository;

    public ServiceTakerService(TblServiceRequestRepository tblServiceRequestRepository) {
        this.tblServiceRequestRepository = tblServiceRequestRepository;
    }

    public TblServiceRequest createServiceRequest(long serviceTakerId, String serviceRequestTitle, String description,
                                                  long serviceCategoryId, String imageList, String videoList, String serviceMilestoneList) {
        tblServiceRequestRepository.save(new TblServiceRequest());

        return new TblServiceRequest();
    }

    public TblServiceRequest acceptBid(long serviceRequestId, long bidId) {
        return null;
    }
}
