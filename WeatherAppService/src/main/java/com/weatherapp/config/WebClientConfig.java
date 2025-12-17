package com.weatherapp.config;

import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class WebClientConfig {

    @Bean("openMetoClient")
    public WebClient getopenMetoClient(OpenMetoConfig openMetoConfig){
        return getWebClient(openMetoConfig);
    }

    private WebClient getWebClient(OpenMetoConfig openMetoConfig) {

        ConnectionProvider provider = ConnectionProvider.builder("openMetoConnectionProvider")
                .maxConnections(openMetoConfig.getMaxConnections())
                .maxIdleTime(Duration.ofSeconds(openMetoConfig.getMaxIdleTime()))
                .maxLifeTime(Duration.ofSeconds(openMetoConfig.getMaxLifeTime()))
                .build();

        HttpClient httpClient = HttpClient.create(provider)
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, openMetoConfig.getConnectionTimeout())
                .responseTimeout(Duration.ofMillis(openMetoConfig.getResponseTimeout()))
                .doOnConnected(conn ->
                        conn.addHandlerLast(new ReadTimeoutHandler(openMetoConfig.getReadTimeout(), TimeUnit.MILLISECONDS))
                                .addHandlerLast(new WriteTimeoutHandler(openMetoConfig.getWriteTimeout(), TimeUnit.MILLISECONDS))
                );;

        return WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .baseUrl(openMetoConfig.getEndpoint())
                .filter(logRequest())
                .filter(logResponse())
                .build();
    }

    private ExchangeFilterFunction logRequest() {
        return ExchangeFilterFunction.ofRequestProcessor(clientRequest -> {
           log.info("➡️ Request: " + clientRequest.method() + " " + clientRequest.url());
            clientRequest.headers().forEach((name, values) ->
                    values.forEach(value -> System.out.println("   " + name + ": " + value))
            );
            return Mono.just(clientRequest);
        });
    }

    private ExchangeFilterFunction logResponse() {
        return ExchangeFilterFunction.ofResponseProcessor(clientResponse -> {
            log.info("⬅️ Response: " + clientResponse.statusCode());
            clientResponse.headers().asHttpHeaders().forEach((name, values) ->
                    values.forEach(value -> System.out.println("   " + name + ": " + value))
            );
            return Mono.just(clientResponse);
        });
    }


}
