package com.sad.coder.controller;

import com.sad.coder.dto.BorrowerActivityDto;
import com.sad.coder.dto.TopBorrowedDto;
import com.sad.coder.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {
    private final AnalyticsService analyticsService;

    @GetMapping("/top-borrowed-books")
    public ResponseEntity<List<TopBorrowedDto>> topBorrowed(@RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(analyticsService.topBorrowed(limit));
    }

    @GetMapping("/borrower-activity")
    public ResponseEntity<List<BorrowerActivityDto>> borrowerActivity() {
        return ResponseEntity.ok(analyticsService.borrowerActivity());
    }
}
