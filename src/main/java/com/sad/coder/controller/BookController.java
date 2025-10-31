package com.sad.coder.controller;

import com.sad.coder.dto.AvailabilitySummaryDto;
import com.sad.coder.dto.BookDto;
import com.sad.coder.dto.CreateBookRequest;
import com.sad.coder.dto.UpdateBookRequest;
import com.sad.coder.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@Validated
public class BookController {
    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookDto> create(@Valid @RequestBody CreateBookRequest req) {
        BookDto dto = bookService.createOrIncrease(req);
        return ResponseEntity.status(201).body(dto);
    }

    @GetMapping
    public  List<BookDto> list(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean available,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction
    ) {
        return bookService.list(category, available, page, size, sortBy, direction);
    }

    @PutMapping("/{id}")
    public BookDto update(@PathVariable UUID id, @Valid @RequestBody UpdateBookRequest req) {
        return bookService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        bookService.softDelete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/similar/{id}")
    public ResponseEntity<List<BookDto>> getSimilarBooks(@PathVariable UUID id) {
        return ResponseEntity.ok(bookService.findSimilarBooks(id));
    }

    @GetMapping("/availabilitysummary")
    public ResponseEntity<List<AvailabilitySummaryDto>> getAvailabilitySummary() {
        return ResponseEntity.ok(bookService.getAvailabilitySummary());
    }
}
