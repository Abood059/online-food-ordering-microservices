package com.foodordering.payment.service;

import com.foodordering.payment.dto.PaymentChargeRequest;
import com.foodordering.payment.dto.PaymentChargeResponse;
import com.foodordering.payment.model.Payment;
import com.foodordering.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public PaymentChargeResponse processPayment(PaymentChargeRequest request) {
        String transactionId = "txn-" + UUID.randomUUID().toString().substring(0, 6);
        String processedAt = Instant.now().toString();
        boolean validAmount = request.getAmount() != null
                && request.getAmount().compareTo(BigDecimal.ZERO) > 0
                && request.getAmount().compareTo(new BigDecimal("1000.00")) <= 0;

        String status = validAmount ? "SUCCEEDED" : "FAILED";

        Payment payment = new Payment(
                transactionId,
                request.getOrderId(),
                request.getCustomerId(),
                request.getAmount(),
                request.getCurrency() != null ? request.getCurrency() : "ILS",
                status,
                processedAt,
                "gw-tok-" + UUID.randomUUID().toString().substring(0, 8),
                "card-ref-masked"
        );
        paymentRepository.save(payment);

        return new PaymentChargeResponse(transactionId, request.getOrderId(), status, processedAt);
    }

    public List<PaymentChargeResponse> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(p -> new PaymentChargeResponse(
                        p.getTransactionId(),
                        p.getOrderId(),
                        p.getStatus(),
                        p.getProcessedAt()))
                .toList();
    }
}
