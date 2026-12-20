package com.example.demo.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("email")
public class EmailNotificationService implements NotificationService {

    @Override
    public void notify(String message) {
        System.out.println("  EMAIL: " + message);
    }
}
