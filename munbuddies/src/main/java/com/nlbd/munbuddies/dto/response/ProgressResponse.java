package com.nlbd.munbuddies.dto.response;

import com.nlbd.munbuddies.db.entity.TblServiceRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class ProgressResponse extends Response {
    private List<ProgressState> progressStates;
    private String currentState;
    private int currentStateOrder;
    private LocalDateTime lastUpdated;
    private boolean canReviewTasker; // New field
    private boolean hasReviewedTasker; // New field
    private TblServiceRequest serviceRequest;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProgressState {
        private Long id;
        private String name;
        private String description;
        private Integer order;
        private boolean isCurrentState;
        private boolean isCompleted;
        private boolean canUpdate;
        private boolean isFinalState;
    }
}