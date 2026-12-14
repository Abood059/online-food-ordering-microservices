package com.foodordering.payment.controller;

import com.foodordering.payment.dto.PaymentChargeRequest;
import com.foodordering.payment.dto.PaymentChargeResponse;
import com.foodordering.payment.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/charge")
    public ResponseEntity<PaymentChargeResponse> charge(@RequestBody PaymentChargeRequest request) {
        PaymentChargeResponse response = paymentService.processPayment(request);
        if ("SUCCEEDED".equals(response.getStatus())) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.status(HttpStatus.PAYMENT_REQUIRED).body(response);
    }

    @GetMapping
    public List<PaymentChargeResponse> getAllPayments() {
        return paymentService.getAllPayments();
    }
}
