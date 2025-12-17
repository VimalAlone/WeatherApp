package com.weatherapp.client;

import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class LlmClient {

    private final ChatClient chatClient;

    public String generateWeatherReport(String prompt){
        return chatClient
                .prompt(prompt)
                .call()
                .content();
    }

}
