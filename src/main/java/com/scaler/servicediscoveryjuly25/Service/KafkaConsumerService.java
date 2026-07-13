package com.scaler.servicediscoveryjuly25.Service;

import com.scaler.servicediscoveryjuly25.Entity.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(
            topics = "order-topic",
            groupId = "order-group"
    )
    public void consume(Order order){

        System.out.println("Received From Kafka");
        System.out.println(order.getOrderId());
        System.out.println(order.getCustomerName());
        System.out.println(order.getAmount());

        System.out.println(order);
    }

}