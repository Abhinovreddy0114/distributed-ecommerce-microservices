package com.example.orderservice.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderRequest {
    private String userId;
    private String productId;
    private Integer quantity;
    private BigDecimal price;
}
