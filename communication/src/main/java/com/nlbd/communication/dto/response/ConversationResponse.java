package com.nlbd.communication.dto.response;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class ConversationResponse extends Response{
    private List<Conversation> conversationList;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Conversation {
        private Long id;
        private Long senderId;
        private Long receiverId;
        private String messageType;
        private String message;
    }
}
