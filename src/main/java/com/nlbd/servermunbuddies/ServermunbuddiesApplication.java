package com.nlbd.servermunbuddies;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.io.IOException;

@SpringBootApplication
@Slf4j
public class ServermunbuddiesApplication {

	@Value("${server.port}")
	public int serverPort;

	@Value("${spring.application.name}")
	public String applicationName;

	public static void main(String[] args) {
		SpringApplication.run(ServermunbuddiesApplication.class, args);
	}

	@EventListener(ApplicationReadyEvent.class)
	public void onApplicationStarted() throws IOException {
        log.info("\n\nServer {} started at port {}\n\n", applicationName.toLowerCase(), serverPort);
	}
}
