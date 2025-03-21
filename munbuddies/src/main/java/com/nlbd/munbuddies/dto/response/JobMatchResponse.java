package com.nlbd.munbuddies.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class JobMatchResponse extends Response {
    private List<JobMatch> matches;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class JobMatch {
        private Long id;
        private String title;
        private String description;
        private String budget;
        private String paymentType; // "Fixed Term" or "Hourly"
        private Long serviceRequestId;
        private Long serviceTakerId;
        private String serviceTakerName;
        private Long categoryId;
        private String categoryName;
        private String imageList; // comma-separated list of image URLs
    }
}