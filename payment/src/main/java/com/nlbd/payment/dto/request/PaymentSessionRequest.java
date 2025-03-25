package com.nlbd.payment.dto.request;

import lombok.Data;

@Data
public class PaymentSessionRequest {
    private Long amount;
    private Long qty;
    private String serviceTitle;
    private Long serviceId;
    private String currency;
}
