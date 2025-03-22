package com.nlbd.munbuddies.db;

import com.nlbd.munbuddies.db.entity.*;
import com.nlbd.munbuddies.db.repository.*;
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
    private final TblServiceTakerRepository serviceTakerRepository;
    private final TblServiceTakerProfileRepository serviceTakerProfileRepository;
    private final TblTaskerRepository taskerRepository;
    private final TblTaskerProfileRepository taskerProfileRepository;
    private final TblServiceRequestRepository serviceRequestRepository;
    private final TblServiceRequestDetailsRepository serviceRequestDetailsRepository;

    @Transactional
    @Override
    public void run(ApplicationArguments args) throws Exception {
        createCategory();
        createServiceTaker();
        createTasker();
        createServiceRequest();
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

    private void createServiceTaker(){
        TblServiceTakerProfile tblServiceTakerProfile =
                serviceTakerProfileRepository.save(TblServiceTakerProfile.builder()
                    .build());

        serviceTakerRepository.save(
                TblServiceTaker.builder()
                        .name("Service taker 1")
                        .serviceTakerProfile(tblServiceTakerProfile)
                        .ratingPointAvg(4.5)
                        .build());
    }

    private void createTasker(){
        TblCategory plumbingCategory = categoryRepository.getReferenceById(1L);

        TblTaskerProfile tasker1Profile = taskerProfileRepository.save(TblTaskerProfile.builder()
                        .serviceCategoryForTasker(plumbingCategory)
                .build());

        taskerRepository.save(
                TblTasker.builder()
                        .name("Tasker 1")
                        .ratingPointAvg(4.0)
                        .serviceCategory(plumbingCategory)
                        .taskerProfile(tasker1Profile)
                        .build()
        );
    }

    private void createServiceRequest() {
        TblCategory plumbingCategory = categoryRepository.getReferenceById(1L);

        TblServiceTaker serviceTaker1 = serviceTakerRepository.getReferenceById(1L);

        TblServiceRequestDetails serviceRequestDetails = serviceRequestDetailsRepository.save(TblServiceRequestDetails.builder()
                        .details("My 415 Elezabeth Ave 2 storied building needs plumbing fix from basement department")
                .build());

        serviceRequestRepository.saveAll(List.of(
            TblServiceRequest.builder()
                    .name("Plumbing needed for my Elezabeth Ave house")
                    .serviceCategory(plumbingCategory)
                    .serviceDetails(serviceRequestDetails)
                    .serviceRequestCreator(serviceTaker1)
                    .build()
        ));
    }
}
