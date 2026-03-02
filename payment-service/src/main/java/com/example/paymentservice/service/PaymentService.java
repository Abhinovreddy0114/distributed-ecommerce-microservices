package com.example.paymentservice.service;

import com.example.common.events.OrderCreatedEvent;
import com.example.common.events.PaymentCompletedEvent;
import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public void processPayment(OrderCreatedEvent event) {
        log.info("Processing payment for Order ID: {}", event.getOrderId());

        // Simple idempotency check
        if (paymentRepository.findByOrderId(event.getOrderId()).isPresent()) {
            log.info("Payment already processed for Order ID: {}", event.getOrderId());
            return;
        }

        // Mock payment processing logic -> assume success
        Payment payment = Payment.builder()
                .orderId(event.getOrderId())
                .amount(event.getPrice().multiply(new java.math.BigDecimal(event.getQuantity())))
                .status("SUCCESS")
                .build();

        paymentRepository.save(payment);

        PaymentCompletedEvent paymentEvent = PaymentCompletedEvent.builder()
                .orderId(payment.getOrderId())
                .paymentId(payment.getId())
                .status(payment.getStatus())
                .build();

        kafkaTemplate.send("payment-completed", payment.getOrderId(), paymentEvent);
        log.info("PaymentCompletedEvent published for Order ID: {}", payment.getOrderId());
    }
}
