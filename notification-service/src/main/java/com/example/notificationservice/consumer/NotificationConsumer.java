package com.example.notificationservice.consumer;

import com.example.common.events.PaymentCompletedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class NotificationConsumer {

    @KafkaListener(topics = "payment-completed", groupId = "notification-group")
    public void handlePaymentCompleted(PaymentCompletedEvent event) {
        log.info("Received PaymentCompletedEvent for Order ID: {}", event.getOrderId());
        
        // Logic to send email/SMS would go here
        log.info("Sending Order Confirmation to User for Order ID: {}", event.getOrderId());
    }
}
