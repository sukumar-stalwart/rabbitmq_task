package com.sharath.order_service.controller;

import com.sharath.order_service.dto.OrderRequest;
import com.sharath.order_service.dto.OrderResponse;
import com.sharath.order_service.service.OrderServiceInterface;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/order")
public class OrderController {

    private OrderServiceInterface service;

    @PostMapping("/place")
    public ResponseEntity<OrderResponse> placeOrder(@Valid  @RequestBody OrderRequest request){
        return ResponseEntity.ok(service.placeOrder(request));
    }


}
