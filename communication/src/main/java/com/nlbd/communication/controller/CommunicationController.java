package com.nlbd.communication.controller;

import com.nlbd.communication.db.entity.TblMessage;
import com.nlbd.communication.dto.response.ConversationResponse;
import com.nlbd.communication.service.MessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("ALL")
@CrossOrigin(value = {"*"})
public class CommunicationController {
    private final MessageService messageService;

    @GetMapping(value = "/getConversation", produces = MediaType.APPLICATION_JSON_VALUE)
    public ConversationResponse getMessages(@RequestParam long userId,
                                            @RequestParam(required = false) Integer offset,
                                            @RequestParam(required = false) Integer count) {
        return messageService.getMessages(userId, offset, count);
    }
}
