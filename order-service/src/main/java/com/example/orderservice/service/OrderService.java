package com.example.orderservice.service;

import com.example.common.events.OrderCreatedEvent;
import com.example.orderservice.dto.OrderRequest;
import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.OrderStatus;
import com.example.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public String createOrder(OrderRequest orderRequest) {
        log.info("Creating order for User: {}", orderRequest.getUserId());

        Order order = Order.builder()
                .userId(orderRequest.getUserId())
                .productId(orderRequest.getProductId())
                .price(orderRequest.getPrice())
                .quantity(orderRequest.getQuantity())
                .status(OrderStatus.PENDING)
                .build();

        orderRepository.save(order);

        OrderCreatedEvent event = OrderCreatedEvent.builder()
                .orderId(order.getId())
                .userId(order.getUserId())
                .productId(order.getProductId())
                .quantity(order.getQuantity())
                .price(order.getPrice())
                .status(order.getStatus().name())
                .build();

        // Publish event to Kafka
        kafkaTemplate.send("order-created", order.getId(), event);
        log.info("OrderCreatedEvent published for Order ID: {}", order.getId());

        return order.getId();
    }
}
