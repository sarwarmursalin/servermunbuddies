package com.nlbd.munbuddies.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class BidResponse extends Response {
    private BidInfo bid;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BidInfo {
        private Long id;
        private String bidInfo;
        private String bidAmountType;
        private float bidAmount;
        private Long taskerId;
        private String taskerName;
        private Long serviceRequestId;
    }
}