package com.nlbd.munbuddies.service;

import com.nlbd.munbuddies.db.entity.TblServiceRequest;
import com.nlbd.munbuddies.db.entity.TblServiceStatus;
import com.nlbd.munbuddies.db.repository.TblBidRepository;
import com.nlbd.munbuddies.db.repository.TblServiceRequestRepository;
import com.nlbd.munbuddies.db.repository.TblServiceStatusRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@SuppressWarnings("ALL")
public class ServiceTakerService {
    private final TblServiceRequestRepository tblServiceRequestRepository;
    private final TblServiceStatusRepository tblServiceStatusRepository;
    private final TblBidRepository tblBidRepository;

    public ServiceTakerService(TblServiceRequestRepository tblServiceRequestRepository,
                               TblServiceStatusRepository tblServiceStatusRepository, TblBidRepository tblBidRepository) {
        this.tblServiceRequestRepository = tblServiceRequestRepository;
        this.tblServiceStatusRepository = tblServiceStatusRepository;
        this.tblBidRepository = tblBidRepository;
    }

    public TblServiceRequest createServiceRequest(long serviceTakerId, String serviceRequestTitle, String description,
                                                  long serviceCategoryId
            //, String imageList, String videoList, String serviceMilestoneList
                                                  ) {

        //tblServiceRequestRepository.save(new TblServiceRequest());

        return new TblServiceRequest();
    }

    public TblServiceRequest acceptBid(long serviceRequestId, long bidId) {
        TblServiceRequest tblServiceRequest = null;
        tblServiceRequest.setServiceStatus(new TblServiceStatus());
        tblServiceRequest.setChoosenTasker(tblBidRepository.findById(1L).get().getTasker());

        return null;
    }

    public TblServiceRequest rateServiceTaker(long serviceRequestId, int rate, String comment) {
        TblServiceRequest tblServiceRequest = new TblServiceRequest();
        tblServiceRequest.getServiceDetails().setServiceTakerRating(rate);
        tblServiceRequest.getServiceDetails().setCompletionCommentForServiceTaker(comment);

        return tblServiceRequestRepository.save(tblServiceRequest);
    }
}
