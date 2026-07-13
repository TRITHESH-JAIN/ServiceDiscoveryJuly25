package com.scaler.servicediscoveryjuly25.controller;


import com.scaler.servicediscoveryjuly25.Entity.Order;
import com.scaler.servicediscoveryjuly25.Service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final KafkaProducerService producerService;

    @PostMapping
    public String publish(@RequestBody Order order){

        producerService.publish(order);

        return "Message Published Successfully";
    }

}