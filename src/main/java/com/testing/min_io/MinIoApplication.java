package com.testing.min_io;

import com.testing.min_io.config.TelegramBotConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@SpringBootApplication
public class MinIoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MinIoApplication.class, args);
	}

    @Bean
    public TelegramBotsApi  telegramBotsApi(TelegramBotConfig telegramBotConfig) throws TelegramApiException {
        TelegramBotsApi telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);
        telegramBotsApi.registerBot(telegramBotConfig);
        return telegramBotsApi;
    }
}
