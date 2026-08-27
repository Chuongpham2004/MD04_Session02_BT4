package org.example.md04_session02_bt4.models.dtos.res;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderResponse {
    private Long id;
    private String customerName;
    private BigDecimal totalAmount;
}
