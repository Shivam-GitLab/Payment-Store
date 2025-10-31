package com.spring.store;

import com.spring.store.model.User;
import com.spring.store.service.UserService.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PayemntStoreApplication {

    public static void main(String[] args) {
        // Start the Spring Boot application
//      SpringApplication.run(PayemntStoreApplication.class, args);
/*
       // Contrusctor Injection
        var orderService1 = new OrderService(new StripePaymentService());
        OrderService orderService2 = new OrderService(new StripePaymentService());
        var orderService3 = new OrderService(new PayPalPaymentService());
        OrderService orderService4 = new OrderService(new PayPalPaymentService());
        orderService1.placeOrder();
        orderService2.placeOrder();
        orderService3.placeOrder();
        orderService4.placeOrder();
*/
//        ApplicationContext context = SpringApplication.run(PayemntStoreApplication.class, args);
//        var orderService1 = context.getBean(OrderService.class);
//        var orderService2 = context.getBean(OrderService.class);
//        var heavyResource = context.getBean(HeavyResource.class);
        // Setter Injection
//        orderService.setPaymentService(new StripePaymentService());
//        orderService.setPaymentService(new PayPalPaymentService());

//        ConfigurableApplicationContext context = SpringApplication.run(PayemntStoreApplication.class, args);
//        var orderService1 = context.getBean(OrderService.class);
//        orderService1.placeOrder();
//        context.close();


/*        ConfigurableApplicationContext context = SpringApplication.run(PayemntStoreApplication.class, args);
        var orderService = context.getBean(OrderService.class);
        var orderService2 = context.getBean(OrderService.class);
        orderService.placeOrder();
        context.close();*/
        ApplicationContext context1 = SpringApplication.run(PayemntStoreApplication.class, args);
        var userService = context1.getBean(UserService.class);
        userService.registerUser(new User(1L, "shiva@gmail.com", "12", "Shiva"));
//        userService.registerUser(new User(1L, "shiva@gmail.com", "12", "Shiva"));
        userService.registerUser(new User(1L, "rohan@gmail.com", "123", "Rohan"));

    }

}
