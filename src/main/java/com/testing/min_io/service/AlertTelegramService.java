package com.testing.min_io.service;

public interface AlertTelegramService {
    void sendAlert(String phoneNumber, String message);
}
