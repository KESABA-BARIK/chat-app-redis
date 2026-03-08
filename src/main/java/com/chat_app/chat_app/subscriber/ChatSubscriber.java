package com.chat_app.chat_app.subscriber;


import org.springframework.stereotype.Component;

@Component
public class ChatSubscriber {
    public void handleMessage(String message) {
        System.out.println("Received Message: " + message);
    }
}
