package com.fabulous.weatherforecastpj.repository;

import com.fabulous.weatherforecastpj.model.FavoriteCity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteCityRepository extends JpaRepository<FavoriteCity, Integer> {
    List<FavoriteCity> findByUserId(Long userId);
    boolean existsByUserIdAndCityName(Long userId,  String cityName);
    // Tìm một thành phố yêu thích dựa vào ID của thành phố VÀ ID của người dùng
    Optional<FavoriteCity> findByIdAndUserId(Long id, Long userId);
}
