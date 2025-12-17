package com.weatherapp.client;

import com.weatherapp.model.OpenMeteoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriBuilder;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.Map;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class OpenMetoInvoker {

    @Qualifier("openMetoClient")
    private final WebClient webClient;

    public Mono<OpenMeteoResponse> fetchWeather(Float lat,Float lon,Map<String, String> queryParams) {

        Function<UriBuilder,URI> uriBuilderFunction = uriBuilder -> buildForecastUri(uriBuilder, lat, lon, queryParams);

        return webClient.get()
                .uri(uriBuilderFunction)
                .retrieve()
                .bodyToMono(OpenMeteoResponse.class);
    }


    private URI buildForecastUri(UriBuilder uriBuilder, Float lat, Float lon, Map<String, String> queryParams) {
        uriBuilder.path("/v1/forecast");
        uriBuilder.queryParam("latitude", lat);
        uriBuilder.queryParam("longitude", lon);
        queryParams.forEach(uriBuilder::queryParam);
        return uriBuilder.build();
    }

}
