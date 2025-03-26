// File: TaskerRatingResponse.java
package com.nlbd.munbuddies.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class TaskerRatingResponse extends Response {
    private Long serviceRequestId;
    private float rating;
    private String comment;
    private LocalDateTime reviewedAt;
    private boolean isReviewSubmitted;
}