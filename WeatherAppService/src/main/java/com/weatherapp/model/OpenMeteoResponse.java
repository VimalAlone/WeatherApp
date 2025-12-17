package com.weatherapp.model;

public record OpenMeteoResponse(Current current) {
    public record Current(Float temperature_2m) {}
}
