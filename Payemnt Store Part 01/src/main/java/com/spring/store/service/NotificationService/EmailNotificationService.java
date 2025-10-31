package com.spring.store.service.NotificationService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import com.spring.store.repository.NotificationService;

@Service("email")
@Primary
public class EmailNotificationService implements NotificationService {
    @Value("${mail.host}")
    private String host;

    @Value("${mail.port}")
    private String port;

    @Override
    public void send(String message) {
        System.out.println("01. Sending Email: " + message);
    }
    public void send (String message, String recipientEmail){
        System.out.println("02. Notification Service: Email");
            System.out.println("Recipient: " + recipientEmail);
            System.out.println("Message: " + message);
            System.out.println("Host: " + host);
            System.out.println("Port: " + port);
            System.out.println( );
    }
}
