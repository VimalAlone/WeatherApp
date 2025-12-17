package com.weatherapp.controller;

import com.weatherapp.api.WeatherReportApi;
import com.weatherapp.model.SuccessResponse;
import com.weatherapp.service.WeatherReadingService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestController
@AllArgsConstructor
public class WeatherReportController implements WeatherReportApi {

    private final WeatherReadingService weatherService;

    @Override
    public Mono<ResponseEntity<SuccessResponse>> weatherGet(
            Float latitude,
            Float longitude,
            ServerWebExchange exchange) {
        return weatherService
                .getCurrentTemperature(latitude, longitude)
                .map(successResponse -> ResponseEntity.ok(successResponse));

    }

}

