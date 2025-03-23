package com.nlbd.communication.dto.request;

import lombok.Data;

@Data
public class SendMessageRequest {
    private long serviceRequestId;
    private String serviceRequestTitle;
    private String message;
    private long senderId;
    private String senderName;
    private long receiverId;
    private String receiverName;
}
