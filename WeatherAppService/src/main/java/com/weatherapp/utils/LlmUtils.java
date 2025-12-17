package com.weatherapp.utils;

import com.weatherapp.service.CurrentTemperature;
import com.weatherapp.service.WeatherReading;
import org.springframework.stereotype.Component;

@Component
public class LlmUtils {

    public String buildPrompt(WeatherReading input) {
        return switch (input) {
            case CurrentTemperature temp -> """
                    Generate a friendly weather report.
                    Current temperature: %s°C.
                    """.formatted(temp.value());
        };
    }
}
