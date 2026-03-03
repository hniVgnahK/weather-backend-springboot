package com.fabulous.weatherforecastpj.controller;

import com.fabulous.weatherforecastpj.dto.WeatherResponseDTO;
import com.fabulous.weatherforecastpj.service.SearchHistoryService;
import com.fabulous.weatherforecastpj.service.WeatherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    private final WeatherService weatherService;
    private final SearchHistoryService searchHistoryService;

    public WeatherController(WeatherService weatherService,  SearchHistoryService searchHistoryService) {
        this.weatherService = weatherService;
        this.searchHistoryService = searchHistoryService;
    }

    /**
     * API: Lấy thời tiết theo tên thành phố
     * Đường dẫn: GET http://localhost:8080/api/weather/city?name=Hanoi
     */
    @GetMapping("/city")
    public ResponseEntity<Object> getWeatherByCityName(@RequestParam String name, Principal principal) {
        try {
            // Gọi Service để lấy dữ liệu
            WeatherResponseDTO weatherData = weatherService.getWeatherForecast(name);

            // Nếu lấy thời tiết thành công (không bị văng lỗi), tự động lưu lịch sử
            // principal.getName() sẽ lấy ra email của người dùng từ Token
            if (principal != null) {
                searchHistoryService.saveSearchAction(principal.getName(), name);
            }

            // Trả về kết quả với mã trạng thái 200 (OK)
            return ResponseEntity.ok(weatherData);
        } catch (Exception e) {
            // Nếu có lỗi (ví dụ: không tìm thấy thành phố), trả về mã 400 (Bad Request) kèm thông báo lỗi
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
