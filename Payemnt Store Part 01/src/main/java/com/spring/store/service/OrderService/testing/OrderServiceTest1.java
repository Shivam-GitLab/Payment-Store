/*
package com.spring.store.service;

import com.spring.store.repository.PaymentService;
import com.spring.store.service.PaymentService.StripePaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class OrderService {


    public void placeOrder() {
        StripePaymentService paymentService = new StripePaymentService();
//        var paymentService = new StripePaymentService();
        paymentService.processPayment(290);
    }

}

@Service
public class OrderServiceTest1 {
//    @Qualifier("paypal")
//    @Autowired
    private final PaymentService paymentService;

    public OrderService() {
    }
    public OrderService(PaymentService paymentService, int x) {
    }


    // Constructor Injection with Qualifier to specify which implementation to use
    @Autowired
    public OrderServiceTest1(@Qualifier("stripe") PaymentService paymentService) {
//    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder() {
        paymentService.processPayment(210);
    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

}



*/
