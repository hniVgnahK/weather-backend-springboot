package com.fabulous.weatherforecastpj.controller;

import com.fabulous.weatherforecastpj.model.SearchHistory;
import com.fabulous.weatherforecastpj.service.SearchHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/history")
public class SearchHistoryController {
    private final SearchHistoryService searchHistoryService;

    public SearchHistoryController(SearchHistoryService searchHistoryService) {
        this.searchHistoryService = searchHistoryService;
    }

    @GetMapping
    public ResponseEntity<?> getHistory(Principal principal) {
        try {
            String email = principal.getName();
            List<SearchHistory> historyList = searchHistoryService.getUserHistory(email);
            return ResponseEntity.ok(historyList);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
