package com.testing.min_io.service.implement;

import com.testing.min_io.config.TelegramBotConfig;
import com.testing.min_io.repository.UserRepository;
import com.testing.min_io.service.AlertTelegramService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlertTelegramServiceImpl implements AlertTelegramService {

    private final UserRepository userRepository;
    private final TelegramBotConfig telegramBotConfig;

    @Override
    public void sendAlert(String phoneNumber, String message) {
        userRepository.findByPhoneNumber(phoneNumber)
                .filter(user -> user.getTelegramId() != null)
                .ifPresent(user -> telegramBotConfig.sendText(user.getTelegramId(), message));

    }
}
