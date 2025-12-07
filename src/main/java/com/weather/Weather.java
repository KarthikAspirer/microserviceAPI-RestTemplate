package com.weather;

import lombok.Data;

@Data
public class Weather {
    private String cityName;
    private double temp;
    private int humidity;
    private int speed;
    private String description;

    public Weather(String cityName, double temp, int humidity, int speed, String description) {
        this.cityName = cityName;
        this.temp = temp;
        this.humidity = humidity;
        this.speed = speed;
        this.description = description;
    }

    public Weather() {
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public double getTemp() {
        return temp;
    }

    public void setTemp(double temp) {
        this.temp = temp;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
