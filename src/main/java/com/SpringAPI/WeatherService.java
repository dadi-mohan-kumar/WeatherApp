package com.SpringAPI;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;

@Service
public class WeatherService {
	@Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponse getWeather(String city) {
        String url = String.format("%s?q=%s&appid=%s&units=metric", apiUrl, city, apiKey);
        JsonNode body = restTemplate.getForObject(url, JsonNode.class);

        return new WeatherResponse(
            body.path("name").asText(),
            body.path("main").path("temp").asDouble(),
            body.path("weather").get(0).path("description").asText(),
            body.path("main").path("humidity").asInt()
        );
    }
}
