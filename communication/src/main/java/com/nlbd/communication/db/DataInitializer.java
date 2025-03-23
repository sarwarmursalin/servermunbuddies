package com.nlbd.communication.db;

import com.nlbd.communication.db.entity.TblMessage;
import com.nlbd.communication.db.entity.TblMessageType;
import com.nlbd.communication.db.repository.TblMessageRepository;
import com.nlbd.communication.db.repository.TblMessageTypeRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
@Slf4j
public class DataInitializer implements ApplicationRunner {
    private final TblMessageTypeRepository messageTypeRepository;
    private final TblMessageRepository messageRepository;

    @Transactional
    @Override
    public void run(ApplicationArguments args) throws Exception {
        createMessageType();
        createMessages();
    }

    private void createMessageType() {
        messageTypeRepository.saveAll(List.of(
                TblMessageType.builder()
                        .messageType("text")
                        .build(),
                TblMessageType.builder()
                        .messageType("image")
                        .build(),
                TblMessageType.builder()
                        .messageType("audio")
                        .build(),
                TblMessageType.builder()
                        .messageType("video")
                        .build()
        ));
    }

    private void createMessages() {
        TblMessageType textMessageType = messageTypeRepository.getReferenceById(1L);

        messageRepository.saveAll(List.of(
            TblMessage.builder()
                    .messageType(textMessageType)
                    .message("Hi I am Mamun")
                    .senderId(1L)
                    .receiverId(2L)
                    .build(),
            TblMessage.builder()
                    .messageType(textMessageType)
                    .message("Hi I am Tahmid")
                    .senderId(1L)
                    .receiverId(2L)
                    .build(),
            TblMessage.builder()
                    .messageType(textMessageType)
                    .message("Hi I am Nafiz")
                    .senderId(1L)
                    .receiverId(2L)
                    .build(),
            TblMessage.builder()
                    .messageType(textMessageType)
                    .message("Hi I am Shantonu")
                    .senderId(2L)
                    .receiverId(1L)
                    .build(),
            TblMessage.builder()
                    .messageType(textMessageType)
                    .message("Hi I am Sarwar")
                    .senderId(2L)
                    .receiverId(1L)
                    .build()
        ));
    }
}
