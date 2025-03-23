package com.nlbd.communication.dto.request;

import lombok.Data;

@Data
public class MarkAsReadRequest {
    private Long messageId;
}
