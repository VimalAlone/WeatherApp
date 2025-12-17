package com.weatherapp.service;

import com.weatherapp.client.OpenMetoInvoker;
import com.weatherapp.model.OpenMeteoResponse;
import com.weatherapp.model.SuccessResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.Map;
import java.util.function.Function;

@Service
@AllArgsConstructor
public class WeatherReadingService {

    private final OpenMetoInvoker openMetoClient;
    private final WeatherReportingService weatherReportingService;

    public Mono<SuccessResponse> getCurrentTemperature(Float lat, Float lon) {
        Map<String, String> params = Map.of(
                "current", "temperature_2m"
        );

        return openMetoClient
                .fetchWeather(lat, lon, params)
                .map(this::temperatureFunction)
                .flatMap(temp ->
                        weatherLlmFunction(temp)
                                .map(llmResponse -> successResponse(llmResponse, lat, lon, temp.value()))
                );
    }

    private CurrentTemperature temperatureFunction(OpenMeteoResponse response){
        return new CurrentTemperature(response.current().temperature_2m());
    }

    private Mono<String> weatherLlmFunction(CurrentTemperature currentTemperature) {
        return Mono.fromCallable(() ->weatherReportingService.generateWeatherReport(currentTemperature))
                .subscribeOn(Schedulers.boundedElastic())
                .onErrorReturn("LLM service is temporarily unavailable.");
    }

    private SuccessResponse successResponse(String llmResponse,Float lat, Float lon,Float temp){
        return new SuccessResponse()
                .latitude(lat)
                .longitude(lon)
                .temperature(temp)
                .llmResponse(llmResponse);
    }


}
