package com.sharath.order_service.dto;

import lombok.Data;

@Data
public class OrderEvent {

    private String traceId;
    private String customerName;
    private String email;
    private String mobile;

    private String orderName;
    private Double amount;
    private String message;
}
