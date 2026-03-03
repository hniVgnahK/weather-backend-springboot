package com.fabulous.weatherforecastpj.dto;

import java.util.List;

public class WeatherResponseDTO {
    private String cityName;
    private String country;
    private List<ForecastItemDTO> forecasts;

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public List<ForecastItemDTO> getForecasts() {
        return forecasts;
    }

    public void setForecasts(List<ForecastItemDTO> forecasts) {
        this.forecasts = forecasts;
    }
}
