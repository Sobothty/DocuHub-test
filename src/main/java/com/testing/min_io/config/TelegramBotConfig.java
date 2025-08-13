package com.testing.min_io.config;

import com.testing.min_io.repository.UserRepository;
import jakarta.validation.constraints.Email;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class TelegramBotConfig extends TelegramLongPollingBot {

    private final UserRepository userRepository;
    @Value("${telegram-bot.token}")
    private String token;

    @Value("${telegram-bot.username}")
    private String botName;

    private final Map<String, Long> emailToChatId = new HashMap<>();

    @Override
    public String getBotUsername() {
        return botName;
    }

    @Override
    public String getBotToken() {
        return token;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage()) {
            return;
        }

        Long chatId = update.getMessage().getChatId();

        // 1️⃣ Handle /start command
        if (update.getMessage().hasText()) {
            String text = update.getMessage().getText();

            if ("/start".equals(text)) {
                sendContactTelegram(chatId);
                return; // Stop here so we don't process it as contact
            }
        }

        // 2️⃣ Handle contact sharing
        if (update.getMessage().hasContact()) {
            String phoneNumber = update.getMessage().getContact().getPhoneNumber();

            System.out.println("📩 [Telegram] Raw phone number: '" + phoneNumber + "'");

            phoneNumber = phoneNumber.replaceAll("\\s+", "")
                    .replace("\u202A", "")
                    .replace("\u202C", "");

            if (!phoneNumber.startsWith("+")) {
                phoneNumber = "+" + phoneNumber;
            }

            System.out.println("📩 [Telegram] Cleaned phone number: '" + phoneNumber + "'");


            String finalPhoneNumber = phoneNumber;

            userRepository.findByPhoneNumber(finalPhoneNumber)
                    .ifPresentOrElse(user -> {
                        user.setTelegramId(chatId);
                        userRepository.save(user);
                        sendText(chatId, "✅ Your Telegram account is now linked to your app profile.");
                    }, () -> {
                        sendText(chatId, "❌ Phone number not found in our system. Please register first.");
                    });
        }
    }


    public void sendContactTelegram(Long chatId) {
        SendMessage sendMessage = new SendMessage(chatId.toString(), "Please share your phone number to link your Telegram account.");

        KeyboardButton contactButton = new KeyboardButton("Share my phone number");
        contactButton.setRequestContact(true);

        KeyboardRow row = new KeyboardRow();
        row.add(contactButton);

        ReplyKeyboardMarkup keyboardMarkup = new ReplyKeyboardMarkup();
        keyboardMarkup.setKeyboard(List.of(row));
        keyboardMarkup.setResizeKeyboard(true);
        keyboardMarkup.setOneTimeKeyboard(true);

        sendMessage.setReplyMarkup(keyboardMarkup);

        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    public void sendText(Long chatId, String text) {
        try {
            execute(new SendMessage(chatId.toString(), text));
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}


