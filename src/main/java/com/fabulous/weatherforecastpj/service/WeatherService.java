package com.fabulous.weatherforecastpj.service;

import com.fabulous.weatherforecastpj.dto.ForecastItemDTO;
import com.fabulous.weatherforecastpj.dto.WeatherResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class WeatherService {
    @Value("${openweathermap.api.key}")
    private String apiKey;
    private final RestTemplate restTemplate = new RestTemplate();

    public Map<String, Double> getCoordinatesByCityName(String cityName){
        String url = String.format("http://api.openweathermap.org/geo/1.0/direct?q=%s&limit=1&appid=%s", cityName, apiKey);
        JsonNode[] response = restTemplate.getForObject(url, JsonNode[].class);

        if (response != null && response.length > 0) {
            JsonNode cityData = response[0];
            Map<String, Double> coords = new HashMap<>();
            coords.put("lat", cityData.get("lat").asDouble());
            coords.put("lon", cityData.get("lon").asDouble());
            return coords;
        }

        // Nếu không tìm thấy thành phố, ném ra một lỗi để Controller xử lý
        throw new RuntimeException("Không tìm thấy tọa độ cho thành phố: " + cityName);
    }

    /**
     * Lấy dữ liệu thời tiết
     */
    public WeatherResponseDTO getWeatherByCoordinates(Double lat, Double lon, String originalCityName) {
        String url = String.format("https://api.openweathermap.org/data/2.5/forecast?lat=%s&lon=%s&units=metric&appid=%s", lat, lon, apiKey);

        // Lấy dữ liệu dưới dạng JsonNode để dễ bóc tách
        JsonNode rootNode = restTemplate.getForObject(url, JsonNode.class);

        if (rootNode == null) {
            throw new RuntimeException("Không thể lấy dữ liệu thời tiết từ OpenWeatherMap");
        }

        // Tạo đối tượng DTO tổng
        WeatherResponseDTO responseDTO = new WeatherResponseDTO();
        responseDTO.setCityName(originalCityName);
        responseDTO.setCountry(rootNode.path("city").path("country").asText());

        // Lấy danh sách dự báo
        List<ForecastItemDTO> forecastList = new java.util.ArrayList<>();
        JsonNode listNode = rootNode.path("list");

        // Lặp qua mảng JSON "list" để lấy từng mốc thời gian
        for (JsonNode node : listNode) {
            ForecastItemDTO item = new ForecastItemDTO();
            item.setDateTime(node.path("dt_txt").asText());
            item.setTemperature(node.path("main").path("temp").asDouble());
            item.setHumidity(node.path("main").path("humidity").asInt());
            item.setPressure(node.path("main").path("pressure").asInt());
            item.setVisibility(node.path("visibility").asInt());

            JsonNode weatherArray = node.path("weather");
            if (weatherArray.isArray() && weatherArray.size() > 0) {
                item.setDescription(weatherArray.get(0).path("description").asText());
            }

            item.setWindSpeed(node.path("wind").path("speed").asDouble());

            forecastList.add(item);
        }

        responseDTO.setForecasts(forecastList);
        return responseDTO;
    }

    public WeatherResponseDTO getWeatherForecast(String cityName) {
        Map<String, Double> coords = getCoordinatesByCityName(cityName);
        return getWeatherByCoordinates(coords.get("lat"), coords.get("lon"), cityName);
    }
}
