package com.example.demo.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("sms")
public class SmsNotificationService implements NotificationService {

    @Override
    public void notify(String message) {
        System.out.println("  SMS: " + message);
    }
}
