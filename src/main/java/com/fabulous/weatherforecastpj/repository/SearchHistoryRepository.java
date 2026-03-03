package com.fabulous.weatherforecastpj.repository;

import com.fabulous.weatherforecastpj.model.SearchHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SearchHistoryRepository extends JpaRepository<SearchHistory, Integer> {
    List<SearchHistory> findByUserIdOrderBySearchTimeDesc(Long userId);
}
