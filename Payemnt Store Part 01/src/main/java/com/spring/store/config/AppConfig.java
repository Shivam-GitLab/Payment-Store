package com.spring.store.config;

import com.spring.store.repository.PaymentService;
import com.spring.store.service.OrderService.OrderService;
import com.spring.store.service.PaymentService.PayPalPaymentService;
import com.spring.store.service.PaymentService.StripePaymentService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
public class AppConfig {

    @Value("${payment-gateway:stripe}")
    private String paymentGateway;
    @Bean
    public PaymentService stripe(){
        return new StripePaymentService();
    }
    @Bean
    public PaymentService paypal(){
        return new PayPalPaymentService();
    }
    @Bean
    @Lazy
    //    @Scope("singleton")
//    @Scope("prototype")
//    @Scope("session")//
//    @Scope("request")// error in console if not running in web environment
    public OrderService orderService(){
        if (paymentGateway.equals("stripe")){
            return new OrderService(stripe());
        }
        return new OrderService(paypal());
    }
}
