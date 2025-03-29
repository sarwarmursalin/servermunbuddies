package com.nlbd.munbuddies.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SendMessageRequest {
    private long serviceRequestId;
    private String serviceRequestTitle;
    private String message;
    private long senderId;
    private String senderName;
    private long receiverId;
    private String receiverName;
}
