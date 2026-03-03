package com.fabulous.weatherforecastpj.service;

import com.fabulous.weatherforecastpj.model.SearchHistory;
import com.fabulous.weatherforecastpj.model.User;
import com.fabulous.weatherforecastpj.repository.SearchHistoryRepository;
import com.fabulous.weatherforecastpj.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SearchHistoryService {
    private final SearchHistoryRepository searchHistoryRepository;
    private final UserRepository userRepository;

    public SearchHistoryService(SearchHistoryRepository searchHistoryRepository, UserRepository userRepository) {
        this.searchHistoryRepository = searchHistoryRepository;
        this.userRepository = userRepository;
    }

    /**
     * Hàm 1: Tự động lưu lịch sử tìm kiếm
     */
    public void saveSearchAction(String email, String cityName) {
        // Tìm người dùng đang thao tác
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));

        // Tạo một bản ghi lịch sử mới
        SearchHistory history = new SearchHistory();
        history.setCityName(cityName);
        history.setSearchTime(LocalDateTime.now()); // Lấy thời gian hiện tại của hệ thống
        history.setUser(user);

        // Lưu vào cơ sở dữ liệu
        searchHistoryRepository.save(history);
    }

    /**
     * Hàm 2: Lấy danh sách lịch sử của người dùng
     */
    public List<SearchHistory> getUserHistory(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));

        // Gọi hàm chúng ta đã định nghĩa trong Repository (đã được sắp xếp giảm dần theo thời gian)
        return searchHistoryRepository.findByUserIdOrderBySearchTimeDesc(user.getId());
    }
}
