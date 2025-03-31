package com.nlbd.munbuddies.controller;

import com.nlbd.munbuddies.db.entity.TblTasker;
import com.nlbd.munbuddies.service.paymentprocessor.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;

@RestController
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("ALL")
@CrossOrigin(value = {"*"})
public class UploadController {
    private final PaymentService paymentService;

//    @PostMapping(value = "/upload", produces = MediaType.APPLICATION_JSON_VALUE)
//    public TblTasker upload(@RequestParam String path,
//                                 @RequestParam String fileName,
//                                 @RequestParam InputStream inputStream) {
//        return paymentService.payToTasker();
//    }
}
