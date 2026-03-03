package com.fabulous.weatherforecastpj.controller;

import com.fabulous.weatherforecastpj.model.FavoriteCity;
import com.fabulous.weatherforecastpj.service.FavoriteCityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("api/favorites")
public class FavoriteCityController {
    private final FavoriteCityService favoriteCityService;

    public FavoriteCityController(FavoriteCityService favoriteCityService) {
        this.favoriteCityService = favoriteCityService;
    }

    /**
     * API 1: Thêm thành phố yêu thích
     * Dùng @RequestParam để lấy tên thành phố trên URL (VD: ?cityName=Hanoi)
     */
    @PostMapping
    public ResponseEntity<?> addFavoriteCity(Principal principal, @RequestParam String cityName) {
        try {
            // principal.getName() chính là email của người dùng (đã được trạm kiểm soát JWT xác thực)
            String email = principal.getName();

            FavoriteCity savedCity = favoriteCityService.addFavoriteCity(email, cityName);
            return ResponseEntity.ok(savedCity);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * API 2: Lấy danh sách thành phố yêu thích
     */
    @GetMapping
    public ResponseEntity<?> getFavoriteCities(Principal principal) {
        try {
            String email = principal.getName();
            List<FavoriteCity> favorites = favoriteCityService.getFavoriteCities(email);
            return ResponseEntity.ok(favorites);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * API 3: Xóa thành phố yêu thích
     * Đường dẫn: DELETE /api/favorites/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeFavoriteCity(Principal principal, @PathVariable Long id) {
        try {
            String email = principal.getName();
            favoriteCityService.removeFavoriteCity(email, id);

            return ResponseEntity.ok("Đã xóa thành phố khỏi danh sách yêu thích thành công!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
