package com.nlbd.munbuddies.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class ServiceTakerStatResponse extends Response {
    private int completedJobs;
    private int pendingJobs;
    private int postedJobs;
    private double profileRating;
}