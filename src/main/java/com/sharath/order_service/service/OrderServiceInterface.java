package com.sharath.order_service.service;

import com.sharath.order_service.dto.OrderRequest;
import com.sharath.order_service.dto.OrderResponse;

public interface OrderServiceInterface {

    OrderResponse placeOrder(OrderRequest request);
}
