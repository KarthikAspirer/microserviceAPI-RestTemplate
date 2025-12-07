package com.weather;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("weatherService")
public class WeatherServiceController {
    @Autowired
    RestTemplate restTemplate;
    @GetMapping("getWeather/{city}")
    //http://localhost:8082/weatherService/getWeather/Chennai
    public ResponseEntity<Weather> getWeather(@PathVariable String city){
        String url = "http://localhost:8081/weather/"+city;
       // System.out.println(url);
        Weather weather = restTemplate.getForObject(url,Weather.class);
        if (weather == null) {
            return ResponseEntity.notFound().build();
        }
      return ResponseEntity.ok(weather);
    }
}
