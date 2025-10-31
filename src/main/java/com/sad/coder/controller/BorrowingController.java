package com.sad.coder.controller;

import com.sad.coder.dto.BorrowRecordDto;
import com.sad.coder.dto.BorrowAndReturnRequest;
import com.sad.coder.service.BorrowingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Validated
public class BorrowingController {
    private final BorrowingService borrowingService;

    @PostMapping("/borrow")
    public ResponseEntity<BorrowRecordDto> borrow(@Valid @RequestBody BorrowAndReturnRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(borrowingService.borrow(req));
    }

    @PostMapping("/return")
    public ResponseEntity<BorrowRecordDto> returned(@Valid @RequestBody BorrowAndReturnRequest req) {
        return ResponseEntity.ok(borrowingService.returned(req));
    }

    @GetMapping("/records/active")
    public ResponseEntity<List<BorrowRecordDto>> activeRecords() {
        return ResponseEntity.ok(borrowingService.activeRecords());
    }
}
