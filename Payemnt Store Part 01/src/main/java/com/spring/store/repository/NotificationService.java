package com.spring.store.repository;

public interface NotificationService {
    void send(String message);
    void send(String message, String recipientEmail);
}
