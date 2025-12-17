package com.weatherapp.service;

import com.weatherapp.client.LlmClient;
import com.weatherapp.utils.LlmUtils;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class WeatherReportingService {

    private final LlmClient llmClient;
    private final LlmUtils  llmUtils;

    public String generateWeatherReport(WeatherReading weatherReading){
            String prompt = llmUtils.buildPrompt(weatherReading);
            return llmClient.generateWeatherReport(prompt);
    }


}
