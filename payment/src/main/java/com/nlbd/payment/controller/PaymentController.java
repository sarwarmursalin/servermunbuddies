package com.nlbd.payment.controller;

import com.nlbd.payment.dto.request.PaymentSessionRequest;
import com.nlbd.payment.dto.response.StripeResponse;
import com.nlbd.payment.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")

public class PaymentController {
    private PaymentService paymentService;

    public PaymentController(PaymentService _paymentService) {
        paymentService = _paymentService;
    }

    @PostMapping(value = "/createPaymentSession", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<StripeResponse> createPaymentSession(@RequestBody PaymentSessionRequest request) {
        StripeResponse response = paymentService.getPaymentSession(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
