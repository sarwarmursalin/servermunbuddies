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
import com.nlbd.munbuddies.dto.UserResponse;
import com.nlbd.munbuddies.dto.request.SendMessageRequest;
import com.nlbd.munbuddies.dto.response.AcceptBidResponse;
import com.nlbd.munbuddies.dto.response.Response;
import com.nlbd.munbuddies.utils.RestClient;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@AllArgsConstructor
@SuppressWarnings("ALL")
public class ServiceTakerService {
    private final TblServiceRequestRepository tblServiceRequestRepository;
    private final TblServiceStatusRepository tblServiceStatusRepository;
    private final TblBidRepository tblBidRepository;
    private final TblServiceTakerRepository tblServiceTakerRepository;
    private final TblCategoryRepository tblCategoryRepository;
    private final TblServiceRequestDetailsRepository tblServiceRequestDetailsRepository;
    private final TblBudgetTypeRepository tblBudgetTypeRepository;
    // Add this field at the top with other dependencies
    private final ProgressService progressService;

    public TblServiceRequest createServiceRequest(long serviceTakerId, String title, String description,
                                                  long serviceCategory, long budgetType, float budget) {
        try {
            // Get service taker
            TblServiceTaker serviceTaker = tblServiceTakerRepository.findById(serviceTakerId)
                    .orElseThrow(() -> new RuntimeException("Service taker not found with ID: " + serviceTakerId));

            // Get service taker
            TblBudgetType tblBudgetType = tblBudgetTypeRepository.findById(budgetType)
                    .orElseThrow(() -> new RuntimeException("Budget type not found with ID: " + budgetType));

            // Get category
            TblCategory category = tblCategoryRepository.findById(serviceCategory)
                    .orElseThrow(() -> new RuntimeException("Category not found with ID: " + serviceCategory));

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
            serviceRequest.setTitle(title);
            serviceRequest.setServiceCategory(category);
            serviceRequest.setServiceStatus(openStatus);
            serviceRequest.setServiceDetails(details);
            serviceRequest.setServiceRequestCreator(serviceTaker);
            serviceRequest.setBudgetType(tblBudgetType);
            serviceRequest.setBudget(budget);

            // Save and return
            return tblServiceRequestRepository.save(serviceRequest);
        } catch (Exception e) {
            log.error("Error creating service request: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to create service request: " + e.getMessage());
        }
    }

    // Replace your existing acceptBid method or update it if you have implementation:
    @Transactional
    public Response acceptBid(long serviceRequestId, long bidId) {
        try {
            // Get the service request
            TblServiceRequest serviceRequest = tblServiceRequestRepository.findById(serviceRequestId)
                    .orElseThrow(() -> new RuntimeException("Service request not found with ID: " + serviceRequestId));

            // Get the bid
            TblBid bid = tblBidRepository.findById(bidId)
                    .orElseThrow(() -> new RuntimeException("Bid not found with ID: " + bidId));

            // Set chosen tasker
            serviceRequest.setChoosenTasker(bid.getTasker());

            // Update service status (assuming ID 2 is "IN_PROGRESS" status)
            TblServiceStatus inProgressStatus = tblServiceStatusRepository.findById(2L)
                    .orElseGet(() -> {
                        TblServiceStatus status = new TblServiceStatus();
                        status.setServiceStatus("IN_PROGRESS");
                        return tblServiceStatusRepository.save(status);
                    });

            serviceRequest.setServiceStatus(inProgressStatus);

            // Save and return
            TblServiceRequest updatedRequest = tblServiceRequestRepository.save(serviceRequest);

            // Initialize task progress
            progressService.initializeTaskProgress(updatedRequest);

            Response response = new RestClient<Response>().postForEntity("http://localhost:8090/communication/sendTextMessage"
                    , SendMessageRequest.builder()
                                    .message("Welcome to my work")
                                    .serviceRequestId(serviceRequest.getId())
                                    .serviceRequestTitle(serviceRequest.getTitle())
                                    .senderId(serviceRequest.getServiceRequestCreator().getUserId())
                                    .senderName(serviceRequest.getServiceRequestCreator().getFullName())
                                    .receiverId(serviceRequest.getChoosenTasker().getUserId())
                                    .receiverName(serviceRequest.getChoosenTasker().getFullName())
                            .build()
                    , Response.class);

            if(response == null || response.getStatus() == Response.STATUS.ERROR){
                return Response.error("Could not send welcome message. Reverting accept bid");
            }

            return AcceptBidResponse.builder()
                    .serviceRequest(updatedRequest)
                    .build();
        } catch (Exception e) {
            log.error("Error accepting bid: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to accept bid: " + e.getMessage());
        }
    }

    public TblServiceRequest rateServiceTaker(long serviceRequestId, int rate, String comment) {
        TblServiceRequest tblServiceRequest = new TblServiceRequest();
        tblServiceRequest.getServiceDetails().setServiceTakerRating(rate);
        tblServiceRequest.getServiceDetails().setCompletionCommentForServiceTaker(comment);

        return tblServiceRequestRepository.save(tblServiceRequest);
    }
}