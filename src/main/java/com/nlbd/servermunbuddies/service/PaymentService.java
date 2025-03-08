package com.nlbd.servermunbuddies.service;

import com.nlbd.servermunbuddies.db.entity.TblTasker;
import com.nlbd.servermunbuddies.db.repository.TblServiceRequestRepository;
import com.nlbd.servermunbuddies.db.repository.TblTaskerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@SuppressWarnings("ALL")
public class PaymentService {
    private final TblServiceRequestRepository tblServiceRequestRepository;
    private final TblTaskerRepository tblTaskerRepository;

    public PaymentService(TblServiceRequestRepository tblServiceRequestRepository,
                          TblTaskerRepository tblTaskerRepository) {
        this.tblServiceRequestRepository = tblServiceRequestRepository;
        this.tblTaskerRepository = tblTaskerRepository;
    }


    public TblTasker payToTasker(long taskerId, long serviceRequestId, float paymentAmount, String paymentMethod) {
        PaymentProcessorFactory.getPaymentProcessor(paymentMethod).pay(paymentAmount);
        return null;
    }
}
