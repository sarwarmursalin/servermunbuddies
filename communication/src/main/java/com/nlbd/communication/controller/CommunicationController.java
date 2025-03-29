package com.nlbd.communication.controller;

import com.nlbd.communication.dto.request.MarkAsReadRequest;
import com.nlbd.communication.dto.request.SendMessageRequest;
import com.nlbd.communication.dto.response.ConversationResponse;
import com.nlbd.communication.dto.response.Response;
import com.nlbd.communication.service.MessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("ALL")
@CrossOrigin(value = {"*"})
public class CommunicationController {
    private final MessageService messageService;

    @GetMapping(value = "/getConversation", produces = MediaType.APPLICATION_JSON_VALUE)
    public ConversationResponse getConversation(@RequestParam long userId,
                                                @RequestParam(required = false) Long serviceRequestId,
                                                @RequestParam(required = false) Integer offset,
                                                @RequestParam(required = false) Integer count) {
        return messageService.getConversation(userId, serviceRequestId, offset, count);
    }

    @GetMapping(value = "/getConversationOfServiceRequest", produces = MediaType.APPLICATION_JSON_VALUE)
    public ConversationResponse getConversationOfServiceRequest(@RequestParam long serviceRequestId,
                                            @RequestParam(required = false) Integer offset,
                                            @RequestParam(required = false) Integer count) {
        return messageService.getConversationOfServiceRequest(serviceRequestId, offset, count);
    }

    @PostMapping(value = "/markAsRead", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response markAsRead(@RequestBody MarkAsReadRequest markAsReadRequest) {
        return messageService.markAsRead(markAsReadRequest.getMessageId());
    }

    @PostMapping(value = "/sendTextMessage", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response sendTextMessage(@RequestBody SendMessageRequest sendMessageRequest) {
        return messageService.sendTextMessage(
                sendMessageRequest.getServiceRequestId(),
                sendMessageRequest.getServiceRequestTitle(),
                sendMessageRequest.getMessage(),
                sendMessageRequest.getSenderId(),
                sendMessageRequest.getSenderName(),
                sendMessageRequest.getReceiverId(),
                sendMessageRequest.getReceiverName());
    }
}
