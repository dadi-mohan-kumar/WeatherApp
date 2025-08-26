package com.SpringAPI;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WeatherController {
	private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/")
    public String home() {
        return "weather";
    }

    @PostMapping("/weather")
    public String getWeather(@RequestParam String city, Model model) {
        try {
            WeatherResponse weather = weatherService.getWeather(city);
            model.addAttribute("weather", weather);
            model.addAttribute("error", null);
        } catch (Exception e) {
            model.addAttribute("error", "City not found.");
        }
        return "weather";
    }
    
    @PostMapping("/weather/aboutme")
    public String getAboutMe() {
    	return "Aboutme";
    }
	
}
