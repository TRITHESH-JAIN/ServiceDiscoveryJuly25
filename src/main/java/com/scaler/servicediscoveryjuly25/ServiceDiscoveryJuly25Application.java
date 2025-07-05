package com.scaler.servicediscoveryjuly25;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServiceDiscoveryJuly25Application {

    public static void main(String[] args) {
        SpringApplication.run(ServiceDiscoveryJuly25Application.class, args);
    }

}
