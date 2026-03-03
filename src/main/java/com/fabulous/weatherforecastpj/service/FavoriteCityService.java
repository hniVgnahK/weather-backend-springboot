package com.fabulous.weatherforecastpj.service;

import com.fabulous.weatherforecastpj.model.FavoriteCity;
import com.fabulous.weatherforecastpj.model.User;
import com.fabulous.weatherforecastpj.repository.FavoriteCityRepository;
import com.fabulous.weatherforecastpj.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class FavoriteCityService {
    private final FavoriteCityRepository favoriteCityRepository;
    private final UserRepository userRepository;
    private final WeatherService weatherService;

    // Tiêm các dependency thông qua constructor
    public FavoriteCityService(FavoriteCityRepository favoriteCityRepository,
                               UserRepository userRepository,
                               WeatherService weatherService) {
        this.favoriteCityRepository = favoriteCityRepository;
        this.userRepository = userRepository;
        this.weatherService = weatherService;
    }

    /**
     * Hàm 1: Thêm thành phố vào danh sách yêu thích
     */
    public FavoriteCity addFavoriteCity(String email, String cityName) {
        // 1. Tìm người dùng dựa trên email (lấy từ Token)
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Lỗi: Không tìm thấy người dùng!"));

        // 2. Kiểm tra xem người dùng đã lưu thành phố này chưa
        if (favoriteCityRepository.existsByUserIdAndCityName(user.getId(), cityName)) {
            throw new RuntimeException("Thành phố '" + cityName + "' đã có trong danh sách yêu thích của bạn!");
        }

        // 3. Gọi Geocoding API để lấy tọa độ (Đồng thời xác thực xem tên thành phố có tồn tại thật không)
        Map<String, Double> coords = weatherService.getCoordinatesByCityName(cityName);

        // 4. Tạo đối tượng và lưu vào Database
        FavoriteCity favoriteCity = new FavoriteCity();
        favoriteCity.setCityName(cityName);
        favoriteCity.setLat(coords.get("lat"));
        favoriteCity.setLon(coords.get("lon"));
        favoriteCity.setUser(user); // Gắn thành phố này cho người dùng hiện tại

        return favoriteCityRepository.save(favoriteCity);
    }

    /**
     * Hàm 2: Xem danh sách thành phố yêu thích
     */
    public List<FavoriteCity> getFavoriteCities(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Lỗi: Không tìm thấy người dùng!"));

        return favoriteCityRepository.findByUserId(user.getId());
    }

    /**
     * Hàm 3: Xóa thành phố khỏi danh sách yêu thích
     */
    public void removeFavoriteCity(String email, Long cityId) {
        // 1. Tìm người dùng đang thao tác
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Lỗi: Không tìm thấy người dùng!"));

        // 2. Tìm thành phố yêu thích.
        // Dùng hàm mới viết ở Repo để đảm bảo thành phố này THUỘC VỀ user đang đăng nhập.
        FavoriteCity cityToDelete = favoriteCityRepository.findByIdAndUserId(cityId, user.getId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thành phố này, hoặc bạn không có quyền xóa!"));

        // 3. Tiến hành xóa khỏi Database
        favoriteCityRepository.delete(cityToDelete);
    }
}
