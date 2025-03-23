//package com.nlbd.munbuddies.service;
//
//import com.nlbd.munbuddies.db.entity.TblServiceRequest;
//import com.nlbd.munbuddies.db.entity.TblServiceStatus;
//import com.nlbd.munbuddies.db.repository.TblBidRepository;
//import com.nlbd.munbuddies.db.repository.TblServiceRequestRepository;
//import com.nlbd.munbuddies.db.repository.TblServiceStatusRepository;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//@Service
//@Slf4j
//@SuppressWarnings("ALL")
//public class ServiceTakerService {
//    private final TblServiceRequestRepository tblServiceRequestRepository;
//    private final TblServiceStatusRepository tblServiceStatusRepository;
//    private final TblBidRepository tblBidRepository;
//
//    public ServiceTakerService(TblServiceRequestRepository tblServiceRequestRepository,
//                               TblServiceStatusRepository tblServiceStatusRepository, TblBidRepository tblBidRepository) {
//        this.tblServiceRequestRepository = tblServiceRequestRepository;
//        this.tblServiceStatusRepository = tblServiceStatusRepository;
//        this.tblBidRepository = tblBidRepository;
//    }
//
//    public TblServiceRequest createServiceRequest(long serviceTakerId, String serviceRequestTitle, String description,
//                                                  long serviceCategoryId
//            //, String imageList, String videoList, String serviceMilestoneList
//                                                  ) {
//
//        //tblServiceRequestRepository.save(new TblServiceRequest());
//
//        return new TblServiceRequest();
//    }
//
//    public TblServiceRequest acceptBid(long serviceRequestId, long bidId) {
//        TblServiceRequest tblServiceRequest = null;
//        tblServiceRequest.setServiceStatus(new TblServiceStatus());
//        tblServiceRequest.setChoosenTasker(tblBidRepository.findById(1L).get().getTasker());
//
//        return null;
//    }
//
//    public TblServiceRequest rateServiceTaker(long serviceRequestId, int rate, String comment) {
//        TblServiceRequest tblServiceRequest = new TblServiceRequest();
//        tblServiceRequest.getServiceDetails().setServiceTakerRating(rate);
//        tblServiceRequest.getServiceDetails().setCompletionCommentForServiceTaker(comment);
//
//        return tblServiceRequestRepository.save(tblServiceRequest);
//    }
//}




package com.nlbd.munbuddies.service;

import com.nlbd.munbuddies.db.entity.*;
import com.nlbd.munbuddies.db.repository.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@SuppressWarnings("ALL")
public class ServiceTakerService {
    private final TblServiceRequestRepository tblServiceRequestRepository;
    private final TblServiceStatusRepository tblServiceStatusRepository;
    private final TblBidRepository tblBidRepository;
    private final TblServiceTakerRepository tblServiceTakerRepository;
    private final TblCategoryRepository tblCategoryRepository;
    private final TblServiceRequestDetailsRepository tblServiceRequestDetailsRepository;

    public ServiceTakerService(TblServiceRequestRepository tblServiceRequestRepository,
                               TblServiceStatusRepository tblServiceStatusRepository,
                               TblBidRepository tblBidRepository,
                               TblServiceTakerRepository tblServiceTakerRepository,
                               TblCategoryRepository tblCategoryRepository,
                               TblServiceRequestDetailsRepository tblServiceRequestDetailsRepository) {
        this.tblServiceRequestRepository = tblServiceRequestRepository;
        this.tblServiceStatusRepository = tblServiceStatusRepository;
        this.tblBidRepository = tblBidRepository;
        this.tblServiceTakerRepository = tblServiceTakerRepository;
        this.tblCategoryRepository = tblCategoryRepository;
        this.tblServiceRequestDetailsRepository = tblServiceRequestDetailsRepository;
    }

    public TblServiceRequest createServiceRequest(long serviceTakerId, String serviceRequestTitle,
                                                  String description, long serviceCategoryId) {
        try {
            // Get service taker
            TblServiceTaker serviceTaker = tblServiceTakerRepository.findById(serviceTakerId)
                    .orElseThrow(() -> new RuntimeException("Service taker not found with ID: " + serviceTakerId));

            // Get category
            TblCategory category = tblCategoryRepository.findById(serviceCategoryId)
                    .orElseThrow(() -> new RuntimeException("Category not found with ID: " + serviceCategoryId));

            // Get default "OPEN" status (assuming ID 1 is OPEN status)
            TblServiceStatus openStatus = tblServiceStatusRepository.findById(1L)
                    .orElseGet(() -> {
                        // If status doesn't exist, create it
                        TblServiceStatus status = new TblServiceStatus();
                        status.setServiceStatus("OPEN");
                        return tblServiceStatusRepository.save(status);
                    });

            // Create service request details
            TblServiceRequestDetails details = new TblServiceRequestDetails();
            details.setDetails(description);
            details = tblServiceRequestDetailsRepository.save(details);

            // Create service request
            TblServiceRequest serviceRequest = new TblServiceRequest();
            serviceRequest.setTitle(serviceRequestTitle);
            serviceRequest.setServiceCategory(category);
            serviceRequest.setServiceStatus(openStatus);
            serviceRequest.setServiceDetails(details);
            serviceRequest.setServiceRequestCreator(serviceTaker);

            // Save and return
            return tblServiceRequestRepository.save(serviceRequest);
        } catch (Exception e) {
            log.error("Error creating service request: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to create service request: " + e.getMessage());
        }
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