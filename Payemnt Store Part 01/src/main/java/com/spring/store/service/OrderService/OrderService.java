package com.spring.store.service.OrderService;

import com.spring.store.repository.PaymentService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Qualifier("stripe")
//    @Qualifier("paypal")
//    @Autowired
    private final PaymentService paymentService;
    @Autowired
    public OrderService(@Qualifier("stripe") PaymentService paymentService) {
//    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("OrderService Created");
    }
    @PostConstruct
    public void init() {
        System.out.println("OrderService PostConstruct");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("OrderService PreDestroy");
    }
    public void placeOrder() {
        paymentService.processPayment(210);
    }
}



