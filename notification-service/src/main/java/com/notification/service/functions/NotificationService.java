package com.notification.service.functions;

import com.notification.service.dto.OrderInformation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;
import java.util.function.Supplier;

@Configuration
public class NotificationService {
    //test
    @Bean
    public Supplier<String> testing() {
        return () -> "This is testing";
    }

    @Bean
    public Supplier<String> checking() {
        return () -> "This is checking";
    }

    @Bean
    public Function<String, String> sayHello() {
        return (message) -> "Check the Function " + message;
    }

    @Bean
    public  Function<OrderInformation, String> orderNotification() {
        return orderInformation -> {
            //logic to send Notification will be in this method
            sendNotification(orderInformation);
            System.out.println("Notification sent...");
            System.out.println(orderInformation.getEmailId());
            System.out.println(orderInformation.getPrice());
            System.out.println(orderInformation.getUserPhone());
            System.out.println(orderInformation.getCreatedAt());
            return orderInformation.getOrderId();
        };
    }

    private void sendNotification(OrderInformation orderInformation) {
    }
}
