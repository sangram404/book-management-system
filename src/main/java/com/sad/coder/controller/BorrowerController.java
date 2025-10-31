package com.sad.coder.controller;

import com.sad.coder.dto.BorrowerDto;
import com.sad.coder.dto.CreateBorrowerRequest;
import com.sad.coder.service.BorrowerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/borrowers")
@RequiredArgsConstructor
@Validated
public class BorrowerController {
    private final BorrowerService borrowerService;

    @PostMapping
    public ResponseEntity<BorrowerDto> create(@Valid @RequestBody CreateBorrowerRequest req) {
        return ResponseEntity.status(201).body(borrowerService.create(req));
    }

    @GetMapping("/{id}/records")
    public ResponseEntity<List<com.sad.coder.dto.BorrowRecordDto>> getHistory(@PathVariable UUID id) {
        return ResponseEntity.ok(borrowerService.getBorrowHistory(id));
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<BorrowerDto>> overdueBorrowers() {
        return ResponseEntity.ok(borrowerService.getOverdueBorrowers());
    }
}
