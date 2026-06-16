package com.sharath.payment_service.dto;

import lombok.Data;

@Data
public class PaymentEvent {

    private String traceId;
    private String customerName;
    private String email;
    private String mobile;

    private String orderName;
    private Double amount;
    private String message;
}
