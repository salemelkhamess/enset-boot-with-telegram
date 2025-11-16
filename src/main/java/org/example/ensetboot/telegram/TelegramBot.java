package org.example.ensetboot.telegram;

import jakarta.annotation.PostConstruct;
import org.example.ensetboot.agents.AIAgent;
import org.springframework.beans.factory.annotation.Value;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

public class TelegramBot extends TelegramLongPollingBot {

    @Value("${telegram.api.key}")
    private String telegramBotToken;
    private AIAgent aiAgent;
    public TelegramBot(AIAgent aiAgent) {
        this.aiAgent = aiAgent;
    }
    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage()) return;
        String messageText = update.getMessage().getText();
        try {
            sendTypingQuestion(update.getMessage().getChatId());
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
        String answer = aiAgent.askAgent(messageText);
        sendTextMessage(update.getMessage().getChatId() ,answer);


    }

    @PostConstruct
    public void  registerTelegramBot() {
        try {
            TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
            api.registerBot(this);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public String getBotUsername() {
        return "EnsetUserBot";
    }

    @Override
    public String getBotToken() {
        return telegramBotToken;
    }


    private void  sendTextMessage(long chatId, String text) {
        SendMessage sendMessage = new SendMessage(String.valueOf(chatId) ,text);
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    private void sendTypingQuestion(long chatId) throws TelegramApiException {

        SendChatAction sendChatAction  = new SendChatAction();
        sendChatAction.setChatId(String.valueOf(chatId));
        sendChatAction.setAction(ActionType.TYPING);
        execute(sendChatAction);

    }
}
