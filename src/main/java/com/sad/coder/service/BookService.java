package com.sad.coder.service;

import com.sad.coder.dto.*;
import com.sad.coder.dto.CreateBookRequest;
import com.sad.coder.entity.Book;
import com.sad.coder.exception.BookManagementException;
import com.sad.coder.mapper.BookMapper;
import com.sad.coder.repository.BookRepository;
import com.sad.coder.repository.BorrowRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.sad.coder.exception.BookManagementException.buildBookManagementException;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    @Transactional
    @CacheEvict(value = "books", allEntries = true)
    public BookDto createOrIncrease(CreateBookRequest req) {
        Book book = bookRepository.findByTitleAndAuthorAndDeletedFalse(req.getTitle(), req.getAuthor())
                .orElseGet(() -> Book.builder()
                        .title(req.getTitle())
                        .author(req.getAuthor())
                        .category(req.getCategory())
                        .totalCopies(0)
                        .availableCopies(0)
                        .build());
        book.setTotalCopies(book.getTotalCopies() + req.getCopies());
        book.setAvailableCopies(book.getAvailableCopies() + req.getCopies());
        book.setAvailable(book.getAvailableCopies() > 0);
        bookRepository.save(book);
        return BookMapper.toDto(book);
    }

    @Cacheable(
            value = "books",
            key = "T(String).format('%s-%s-%s-%s-%s-%s', #category, #available, #page, #size, #sortBy, #direction)"
    )
    public  List<BookDto> list(String category, Boolean available, int page, int size, String sortBy, String direction) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(direction), sortBy));
        Specification<Book> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.isFalse(root.get("deleted")));
            if (category != null && !category.isBlank()) predicates.add(cb.equal(root.get("category"), category));
            if (available != null) {
                if (available) predicates.add(cb.greaterThan(root.get("availableCopies"), 0));
                else predicates.add(cb.equal(root.get("availableCopies"), 0));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        Page<Book> pageResult = bookRepository.findAll(spec, pageable);
        return pageResult.getContent().stream().map(BookMapper::toDto).collect(Collectors.toList());
    }

    @Transactional
    @CacheEvict(value = "books", allEntries = true)
    public BookDto update(UUID id, UpdateBookRequest req) {
        Book book = bookRepository.findById(id).orElseThrow(() ->  buildBookManagementException(BookManagementException.Code.BMS_006,"INVALID", HttpStatus.BAD_REQUEST));
        if (req.getTitle() != null)
            book.setTitle(req.getTitle());
        if (req.getAuthor() != null)
            book.setAuthor(req.getAuthor());
        if (req.getCategory() != null)
            book.setCategory(req.getCategory());
        if (req.getTotalCopies() != null) {
            int oldTotal = book.getTotalCopies();
            int newTotal = req.getTotalCopies();
            if (newTotal < 0) throw buildBookManagementException(BookManagementException.Code.BMS_001,"INVALID", HttpStatus.BAD_REQUEST);
            int delta = newTotal - oldTotal;
            book.setTotalCopies(newTotal);
            book.setAvailableCopies(Math.max(0, book.getAvailableCopies() + delta));
            book.setAvailable(book.getAvailableCopies() > 0);
        }
        bookRepository.save(book);
        return BookMapper.toDto(book);
    }

    @Transactional
    @CacheEvict(value = "books", allEntries = true)
    public void softDelete(UUID id) {
        Book b = bookRepository.findById(id).orElseThrow(() -> buildBookManagementException(BookManagementException.Code.BMS_006,"INVALID", HttpStatus.BAD_REQUEST));
        boolean hasActive = borrowRecordRepository.existsByBookIdAndReturnDateIsNull(id);
        if (hasActive) throw buildBookManagementException(BookManagementException.Code.BMS_002,"INVALID", HttpStatus.BAD_REQUEST);
        b.setDeleted(true);
        bookRepository.save(b);
    }

    public List<BookDto> findSimilarBooks(UUID bookId) {
        Book baseBook = bookRepository.findById(bookId)
                .orElseThrow(() -> buildBookManagementException(BookManagementException.Code.BMS_006,"INVALID", HttpStatus.BAD_REQUEST));

        List<Book> similarBooks = bookRepository.findSimilarBooks(
                bookId,
                baseBook.getCategory(),
                baseBook.getAuthor()
        );

        return similarBooks.stream()
                .map(BookMapper::toDto)
                .collect(Collectors.toList());
    }


    public List<AvailabilitySummaryDto> getAvailabilitySummary() {
        return bookRepository.getAvailabilitySummary().stream()
                .map(p -> new AvailabilitySummaryDto(p.getCategory(), p.getAvailable(), p.getTotal()))
                .collect(Collectors.toList());
    }
}
