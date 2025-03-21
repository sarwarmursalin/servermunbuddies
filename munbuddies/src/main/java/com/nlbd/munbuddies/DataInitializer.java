package com.nlbd.munbuddies;

import com.nlbd.munbuddies.db.entity.*;
import com.nlbd.munbuddies.db.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(
            TblCategoryRepository categoryRepo,
            TblTaskerRepository taskerRepo,
            TblServiceTakerRepository serviceTakerRepo) {

        return args -> {
            try {
                // Create a category
                TblCategory category = new TblCategory();
                category.setName("Plumbing");
                category = categoryRepo.save(category);
                System.out.println("Created category: " + category.getId());

                // Create service taker with minimal data
                TblServiceTaker serviceTaker = new TblServiceTaker();
                serviceTaker.setName("Service Taker 1");
                serviceTaker.setRatingPointAvg(4.6);

                serviceTaker = serviceTakerRepo.save(serviceTaker);
                System.out.println("Created service taker: " + serviceTaker.getId());

                // Create a tasker with minimal data
                TblTasker tasker = new TblTasker();
                tasker.setName("Bob Builder");
                tasker.setServiceCategory(category);
                tasker.setRatingPointAvg(4.8);
                // Don't set TaskerProfile for now

                tasker = taskerRepo.save(tasker);
                System.out.println("Created tasker: " + tasker.getId());

                System.out.println("Database initialized successfully with minimal data!");
            } catch (Exception e) {
                System.err.println("Error initializing database: " + e.getMessage());
                e.printStackTrace();
            }
        };
    }
}