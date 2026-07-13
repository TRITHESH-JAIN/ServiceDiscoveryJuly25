package com.scaler.servicediscoveryjuly25.Service;

import com.scaler.servicediscoveryjuly25.Entity.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, Order> kafkaTemplate;

    public void publish(Order order){

        kafkaTemplate.send("order-topic", order);

        System.out.println("Published : " + order);
    }

}