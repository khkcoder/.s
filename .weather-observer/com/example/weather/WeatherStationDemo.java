package com.example.weather;

public class WeatherStationDemo {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherData);

        weatherData.setMeasurements(30.4f, 65.2f, 1013.1f);
        weatherData.setMeasurements(32.1f, 70.0f, 1012.5f);
        weatherData.setMeasurements(28.5f, 90.1f, 1009.8f);
    }
}
