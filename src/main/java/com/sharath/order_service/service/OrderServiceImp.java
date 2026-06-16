package com.sharath.order_service.service;


import com.sharath.order_service.dto.OrderEvent;
import com.sharath.order_service.dto.OrderRequest;
import com.sharath.order_service.dto.OrderResponse;
import com.sharath.order_service.entity.OrderEntity;
import com.sharath.order_service.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class OrderServiceImp implements OrderServiceInterface {

    private OrderRepository repo;
    private RabbitTemplate rabbitTemplate;


    @Override
    public OrderResponse placeOrder(OrderRequest request) {

        String traceId;

        do {
            traceId = UUID.randomUUID().toString();
        } while (repo.existsByTraceId(traceId));

        OrderEntity order = new OrderEntity();
//        System.out.println("Customer Name: " + request.getCustomerName());
        order.setCustomerName(request.getCustomerName());
//        System.out.println("Customer Name: " + request.getCustomerName());
        order.setEmail(request.getEmail());
        order.setMobile(request.getMobile());
        order.setOrderName(request.getOrderName());
        order.setAmount(request.getAmount());
        order.setTraceId(traceId);

        repo.save(order);

        OrderEvent event = new OrderEvent();
        event.setTraceId(traceId);
        event.setCustomerName(request.getCustomerName());
        event.setEmail(request.getEmail());
        event.setMobile(request.getMobile());
        event.setOrderName(request.getOrderName());
        event.setAmount(request.getAmount());
        event.setMessage("Order Created");

        rabbitTemplate.convertAndSend(
                "user.queue",
                event
        );

        OrderResponse response = new OrderResponse();

        response.setTraceId(traceId);
        response.setCustomerName(request.getCustomerName());
        response.setEmail(request.getEmail());
        response.setMobile(request.getMobile());
        response.setOrderName(request.getOrderName());
        response.setAmount(request.getAmount());
        response.setMessage("Order Placed Successfully");

        System.out.println("=========== ORDER RESPONSE ===========");
        System.out.println("{");
        System.out.println("  \"traceId\": \"" + response.getTraceId() + "\",");
        System.out.println("  \"customerName\": \"" + response.getCustomerName() + "\",");
        System.out.println("  \"email\": \"" + response.getEmail() + "\",");
        System.out.println("  \"mobile\": \"" + response.getMobile() + "\",");
        System.out.println("  \"orderName\": \"" + response.getOrderName() + "\",");
        System.out.println("  \"amount\": " + response.getAmount() + ",");
        System.out.println("  \"message\": \"" + response.getMessage() + "\"");
        System.out.println("}");
        System.out.println("======================================");
        return response;
    }
}