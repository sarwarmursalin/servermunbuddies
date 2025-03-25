package com.nlbd.munbuddies.controller;

import com.nlbd.munbuddies.dto.response.Response;
import com.nlbd.munbuddies.service.UserDetailsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("ALL")
@CrossOrigin(value = {"*"})
public class UserDetailsController {
    private final UserDetailsService userDetailsService;

    @GetMapping(value = "/getUserDetails", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response getUserDetails(@RequestParam String email) {
        return userDetailsService.getUserDetails(email);
    }

    @GetMapping(value = "/getUserAvatarUrl", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response getUserAvatarUrl(@RequestParam Long userId) {
        return userDetailsService.getUserAvatarUrl(userId);
    }
}
