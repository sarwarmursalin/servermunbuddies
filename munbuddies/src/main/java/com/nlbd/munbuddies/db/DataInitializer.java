package com.nlbd.munbuddies.db;

import com.nlbd.munbuddies.db.entity.*;
import com.nlbd.munbuddies.db.repository.*;
import com.nlbd.munbuddies.service.ProgressService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
@Slf4j
public class DataInitializer implements ApplicationRunner {
    private final TblCategoryRepository categoryRepository;
    private final TblServiceStatusRepository serviceStatusRepository;
    private final TblBudgetTypeRepository budgetTypeRepository;
    private final TblServiceTakerRepository serviceTakerRepository;
    private final TblServiceTakerProfileRepository serviceTakerProfileRepository;
    private final TblTaskerRepository taskerRepository;
    private final TblTaskerProfileRepository taskerProfileRepository;
    private final TblServiceRequestRepository serviceRequestRepository;
    private final TblServiceRequestDetailsRepository serviceRequestDetailsRepository;
    // Add this field at the top with other dependencies
    private final ProgressService progressService;
    private final TblBidAmountTypeRepository tblBidAmountTypeRepository;
    private final TblTaskerReviewStatusRepository taskerReviewStatusRepository;


    @Transactional
    @Override
    public void run(ApplicationArguments args) throws Exception {
        createCategory();
        createServiceStatus();
        createBudgetType();
        createBidAmountType(); // Add this line
        createServiceTaker();
        createTasker();
        createServiceRequest();

        // Add this line
        progressService.initializeTaskProgressStates();
    }

    private void createCategory(){
        categoryRepository.saveAll(List.of(
                TblCategory.builder()
                        .category("Plumbing")
                        .build(),
                TblCategory.builder()
                        .category("Cooking")
                        .build(),
                TblCategory.builder()
                        .category("Electrician")
                        .build(),
                TblCategory.builder()
                        .category("Lawn cleaner")
                        .build(),
                TblCategory.builder()
                        .category("Gardener")
                        .build(),
                TblCategory.builder()
                        .category("Kitchen cleaner")
                        .build()
                ));
    }

    private void createServiceStatus() {
        serviceStatusRepository.saveAll(List.of(
                TblServiceStatus.builder()
                        .serviceStatus("OPEN")
                        .build(),
                TblServiceStatus.builder()
                        .serviceStatus("IN_PROGRESS")
                        .build(),
                TblServiceStatus.builder()
                        .serviceStatus("COMPLETED")
                        .build()
        ));
    }

    private void createBudgetType(){
        budgetTypeRepository.saveAll(List.of(
                TblBudgetType.builder()
                        .budgetType("Hourly Rate")
                        .build(),
                TblBudgetType.builder()
                    .budgetType("Fixed Rate")
                    .build()
                ));
    }

    private void createServiceTaker(){
        TblServiceTakerProfile tblServiceTaker1Profile =
                serviceTakerProfileRepository.save(TblServiceTakerProfile.builder()
                        .avatar("https://api.dicebear.com/7.x/miniavs/svg?seed=2")
                        .address("200 Torbay Road, St.John's, NL, Canada")
                    .build());

        serviceTakerRepository.save(
                TblServiceTaker.builder()
                        .fullName("Mirza Nafiz")
                        .userId(2L)
                        .userProfile(tblServiceTaker1Profile)
                        .ratingPointAvg(0.0)
                        .build()
        );

        TblServiceTakerProfile tblServiceTaker2Profile =
                serviceTakerProfileRepository.save(TblServiceTakerProfile.builder()
                        .avatar("https://api.dicebear.com/7.x/miniavs/svg?seed=4")
                        .address("220 Torbay Road, St.John's, NL, Canada")
                        .build());

        serviceTakerRepository.save(
                TblServiceTaker.builder()
                        .fullName("Sarwar Mursalin")
                        .userId(4L)
                        .userProfile(tblServiceTaker2Profile)
                        .ratingPointAvg(0.0)
                        .build()
        );
    }

    private void createTasker(){
        TblCategory cookingCategory = categoryRepository.getReferenceById(2L);
        TblBudgetType hourlyRate = budgetTypeRepository.getReferenceById(1L);
        TblBudgetType fixedRate = budgetTypeRepository.getReferenceById(2L);

        TblTaskerProfile tasker1Profile = taskerProfileRepository.save(TblTaskerProfile.builder()
                        .avatar("https://api.dicebear.com/7.x/miniavs/svg?seed=1")
                        .budgetType(hourlyRate)
                        .payRate(16)
                        .address("415 Elizabeth Ave, St.John's, NL, Canada")
                        .providedServiceCategory(cookingCategory.getCategory())
                .build());

        taskerRepository.saveAll(List.of(
                TblTasker.builder()
                        .fullName("G M Al Mamun")
                        .userId(1L)
                        .ratingPointAvg(0.0)
                        .serviceCategory(cookingCategory)
                        .userProfile(tasker1Profile)
                        .build()
                )
        );

        TblTaskerProfile tasker2Profile = taskerProfileRepository.save(TblTaskerProfile.builder()
                .avatar("https://api.dicebear.com/7.x/miniavs/svg?seed=3")
                .budgetType(fixedRate)
                .payRate(100)
                .address("420 Elizabeth Ave, St.John's, NL, Canada")
                .providedServiceCategory(cookingCategory.getCategory())
                .build());

        taskerRepository.saveAll(List.of(
                        TblTasker.builder()
                                .fullName("Tahmidul Hasan")
                                .userId(3L)
                                .ratingPointAvg(0.0)
                                .serviceCategory(cookingCategory)
                                .userProfile(tasker2Profile)
                                .build()
                )
        );
    }

    private void createServiceRequest() {
        TblCategory plumbingCategory = categoryRepository.getReferenceById(1L);
        TblServiceStatus serviceStatusOpen = serviceStatusRepository.getReferenceById(1L);
        TblBudgetType fixedTerm  = budgetTypeRepository.getReferenceById(1L);
        TblBudgetType hourly = budgetTypeRepository.getReferenceById(2L);

        TblServiceTaker serviceTaker1 = serviceTakerRepository.getReferenceById(1L);

        TblServiceRequestDetails serviceRequestDetails1 = serviceRequestDetailsRepository.save(TblServiceRequestDetails.builder()
                        .details("My 415 Elezabeth Ave 1, 2 storied building needs plumbing fix from basement department")
                .build());
        TblServiceRequestDetails serviceRequestDetails2 = serviceRequestDetailsRepository.save(TblServiceRequestDetails.builder()
                .details("My 415 Elezabeth Ave 2, 2 storied building needs plumbing fix from basement department")
                .build());
        TblServiceRequestDetails serviceRequestDetails3 = serviceRequestDetailsRepository.save(TblServiceRequestDetails.builder()
                .details("My 415 Elezabeth Ave 3, 2 storied building needs plumbing fix from basement department")
                .build());
        TblServiceRequestDetails serviceRequestDetails4 = serviceRequestDetailsRepository.save(TblServiceRequestDetails.builder()
                .details("My 415 Elezabeth Ave 4, 2 storied building needs plumbing fix from basement department")
                .build());
        TblServiceRequestDetails serviceRequestDetails5 = serviceRequestDetailsRepository.save(TblServiceRequestDetails.builder()
                .details("My 415 Elezabeth Ave 5, 2 storied building needs plumbing fix from basement department")
                .build());

        serviceRequestRepository.saveAll(List.of(
            TblServiceRequest.builder()
                    .title("Plumbing needed for my Elezabeth Ave house1")
                    .serviceCategory(plumbingCategory)
                    .serviceStatus(serviceStatusOpen)
                    .budget(500)
                    .budgetType(fixedTerm)
                    .serviceDetails(serviceRequestDetails1)
                    .serviceRequestCreator(serviceTaker1)
                    .build(),
                TblServiceRequest.builder()
                        .title("Plumbing needed for my Elezabeth Ave house 2")
                        .serviceCategory(plumbingCategory)
                        .serviceStatus(serviceStatusOpen)
                        .budget(200)
                        .budgetType(fixedTerm)
                        .serviceDetails(serviceRequestDetails2)
                        .serviceRequestCreator(serviceTaker1)
                        .build(),
                TblServiceRequest.builder()
                        .title("Plumbing needed for my Elezabeth Ave house 3")
                        .serviceCategory(plumbingCategory)
                        .serviceStatus(serviceStatusOpen)
                        .budget(300)
                        .budgetType(fixedTerm)
                        .serviceDetails(serviceRequestDetails3)
                        .serviceRequestCreator(serviceTaker1)
                        .build(),
                TblServiceRequest.builder()
                        .title("Plumbing needed for my Elezabeth Ave house 4")
                        .serviceCategory(plumbingCategory)
                        .serviceStatus(serviceStatusOpen)
                        .budget(25)
                        .budgetType(hourly)
                        .serviceDetails(serviceRequestDetails4)
                        .serviceRequestCreator(serviceTaker1)
                        .build(),
                TblServiceRequest.builder()
                        .title("Plumbing needed for my Elezabeth Ave house5")
                        .serviceCategory(plumbingCategory)
                        .serviceStatus(serviceStatusOpen)
                        .budget(40)
                        .budgetType(hourly)
                        .serviceDetails(serviceRequestDetails5)
                        .serviceRequestCreator(serviceTaker1)
                        .build()
        ));
    }


    private void createBidAmountType() {
        tblBidAmountTypeRepository.saveAll(List.of(
                TblBidAmountType.builder()
                        .name("Fixed")
                        .build(),
                TblBidAmountType.builder()
                        .name("Hourly")
                        .build()
        ));
    }
}
