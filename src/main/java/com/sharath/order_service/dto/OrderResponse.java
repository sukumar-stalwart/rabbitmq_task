package com.sharath.order_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {

    private String traceId;
    private String customerName;
    private String email;
    private String mobile;
    private String orderName;
    private Double amount;
    private String message;
}