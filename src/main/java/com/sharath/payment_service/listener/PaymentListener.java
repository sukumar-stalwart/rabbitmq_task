package com.sharath.payment_service.listener;

import com.sharath.payment_service.config.RabbitConfig;
import com.sharath.payment_service.dto.PaymentEvent;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PaymentListener {

    private RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = RabbitConfig.PAYMENT_QUEUE)
    public void processPayment(PaymentEvent event) {

        System.out.println("PAYMENT SERVICE RECEIVED");

        rabbitTemplate.convertAndSend("notification.queue", event);

        System.out.println("========= PAYMENT RESPONSE =========");
        System.out.println("{");
        System.out.println("  \"traceId\": \"" + event.getTraceId() + "\",");
        System.out.println("  \"customerName\": \"" + event.getCustomerName() + "\",");
        System.out.println("  \"email\": \"" + event.getEmail() + "\",");
        System.out.println("  \"mobile\": \"" + event.getMobile() + "\",");
        System.out.println("  \"orderName\": \"" + event.getOrderName() + "\",");
        System.out.println("  \"amount\": " + event.getAmount() + ",");
        System.out.println("  \"message\": \"" + "Payment Placed Successfully" + "\"");
        System.out.println("}");
        System.out.println("====================================");

    }
}
