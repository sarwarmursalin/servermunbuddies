package com.nlbd.servermunbuddies.controller;

import com.nlbd.servermunbuddies.db.entity.TblTasker;
import com.nlbd.servermunbuddies.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("ALL")
@CrossOrigin(value = {"*"})
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping(value = "/payToTasker", produces = MediaType.APPLICATION_JSON_VALUE)
    public TblTasker payToTasker(@RequestParam long taskerId,
                                 @RequestParam long serviceRequestId,
                                 @RequestParam float paymentAmount,
                                 @RequestParam String paymentMethod) {
        return paymentService.payToTasker(taskerId, serviceRequestId, paymentAmount, paymentMethod);
    }
}
