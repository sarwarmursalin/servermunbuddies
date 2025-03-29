package com.nlbd.communication.service;

import com.nlbd.communication.db.entity.TblMessage;
import com.nlbd.communication.db.entity.TblMessageType;
import com.nlbd.communication.db.repository.TblMessageRepository;
import com.nlbd.communication.db.repository.TblMessageTypeRepository;
import com.nlbd.communication.dto.response.ConversationResponse;
import com.nlbd.communication.dto.response.Response;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
@SuppressWarnings("ALL")
public class MessageService {
    private final TblMessageRepository messageRepository;
    private final TblMessageTypeRepository messageTypeRepository;

    public ConversationResponse getConversation(long userId, Long serviceRequestId, Integer offset, Integer count) {
        try {
            List<TblMessage> messageList = null;
            if(serviceRequestId == null) {
                messageList = messageRepository.getMessageWhereUserIsReceiver(userId);
            }
            else{
                messageList = messageRepository.getMessageWhereUserIsReceiverAndForServiceRequest(userId, serviceRequestId);
            }

            List<ConversationResponse.Conversation> conversations = messageList.stream()
                    .map(conversation -> ConversationResponse.Conversation.builder()
                            .id(conversation.getId())
                            .message(conversation.getMessage())
                            .senderId(conversation.getSenderId())
                            .senderName(conversation.getSenderName())
                            .receiverId(conversation.getReceiverId())
                            .receiverName(conversation.getReceiverName())
                            .serviceRequestId(conversation.getServiceRequestId())
                            .serviceRequestTitle(conversation.getServiceRequestTitle())
                            .messageType(conversation.getMessageType().getMessageType())
                            .messageTime(conversation.getMessageTime())
                            .isViewed(conversation.getIsViewed())
                            .build())
                    .collect(Collectors.toList());

            return ConversationResponse.builder()
                    .status(Response.STATUS.OK)
                    .statusCode(200)
                    .message("Successfully retrieved conversation list")
                    .conversationList(conversations)
                    .build();
        } catch (Exception e) {
            log.error("Error creating service request: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to create service request: " + e.getMessage());
        }
    }

    public Response markAsRead(long messageId) {
        try {
            TblMessage message = messageRepository.findById(messageId).get();

            message.setIsViewed(true);
            messageRepository.save(message);

            return Response.builder()
                    .status(Response.STATUS.OK)
                    .statusCode(200)
                    .message("Successfully marked as viewed")
                    .build();
        } catch (Exception e) {
            log.error("Error creating service request: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to mark message as read: " + e.getMessage());
        }
    }

    public ConversationResponse getConversationOfServiceRequest(long serviceRequestId, Integer offset, Integer count) {
        try {
            List<TblMessage> messageList = messageRepository.getMessageOfServiceRequest(serviceRequestId);

            List<ConversationResponse.Conversation> conversations = messageList.stream()
                    .map(conversation -> ConversationResponse.Conversation.builder()
                            .id(conversation.getId())
                            .message(conversation.getMessage())
                            .senderId(conversation.getSenderId())
                            .senderName(conversation.getSenderName())
                            .receiverId(conversation.getReceiverId())
                            .receiverName(conversation.getReceiverName())
                            .serviceRequestId(conversation.getServiceRequestId())
                            .serviceRequestTitle(conversation.getServiceRequestTitle())
                            .messageType(conversation.getMessageType().getMessageType())
                            .messageTime(conversation.getMessageTime())
                            .isViewed(conversation.getIsViewed())
                            .build())
                    .collect(Collectors.toList());

            return ConversationResponse.builder()
                    .status(Response.STATUS.OK)
                    .statusCode(200)
                    .message("Successfully retrieved conversation list")
                    .conversationList(conversations)
                    .build();
        } catch (Exception e) {
            log.error("Error to retrieve conversation of service request: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to retrieve conversation list of service request: " + e.getMessage());
        }
    }

    public Response sendTextMessage(long serviceRequestId, String serviceRequestTitle, String message,
                                    long senderId, String senderName, long receiverId, String receiverName) {
        try {
            TblMessageType textMessageType = messageTypeRepository.getReferenceById(1L);

            TblMessage tblMessage = TblMessage.builder()
                    .serviceRequestTitle(serviceRequestTitle)
                    .serviceRequestId(serviceRequestId)
                    .messageType(textMessageType)
                    .messageTime(LocalDateTime.now())
                    .isViewed(false)
                    .message(message)
                    .senderId(senderId)
                    .senderName(senderName)
                    .receiverId(receiverId)
                    .receiverName(receiverName)
                    .build();

            messageRepository.save(tblMessage);

            return Response.builder()
                    .status(Response.STATUS.OK)
                    .statusCode(200)
                    .message("Successfully sent message")
                    .build();
        } catch (Exception e) {
            log.error("Error creating service request: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to create service request: " + e.getMessage());
        }
    }
}
