package com.sad.coder.service;

import com.sad.coder.dto.BorrowRecordDto;
import com.sad.coder.dto.BorrowAndReturnRequest;
import com.sad.coder.entity.Book;
import com.sad.coder.entity.BorrowRecord;
import com.sad.coder.entity.Borrower;
import com.sad.coder.entity.FinePolicy;
import com.sad.coder.exception.BookManagementException;
import com.sad.coder.mapper.BorrowRecordMapper;
import com.sad.coder.repository.BookRepository;
import com.sad.coder.repository.BorrowRecordRepository;
import com.sad.coder.repository.BorrowerRepository;
import com.sad.coder.repository.FinePolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

import static com.sad.coder.exception.BookManagementException.buildBookManagementException;

@Service
@RequiredArgsConstructor
public class BorrowingService {
    private final BorrowRecordRepository recordRepository;
    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;
    private final FinePolicyRepository finePolicyRepository;

    private static final double DEFAULT_FINE_PER_DAY = 10.0;

    @Transactional
    public BorrowRecordDto borrow(BorrowAndReturnRequest req) {
        UUID borrowerId = req.getBorrowerId();
        UUID bookId = req.getBookId();

        Borrower borrower = borrowerRepository.findById(borrowerId)
                .orElseThrow(() -> buildBookManagementException(
                        BookManagementException.Code.BMS_007,
                        "INVALID_BORROWER",
                        HttpStatus.BAD_REQUEST
                ));


        boolean alreadyBorrowed = recordRepository.existsByBorrowerIdAndBookIdAndReturnDateIsNull(borrowerId, bookId);
        if (alreadyBorrowed) {
            throw buildBookManagementException(
                    BookManagementException.Code.BMS_008,
                    "BORROWER_ALREADY_HAS_THIS_BOOK",
                    HttpStatus.BAD_REQUEST
            );
        }

        long activeCount = recordRepository.countByBorrowerIdAndReturnDateIsNull(borrowerId);
        if (activeCount >= borrower.getMaxBorrowLimit()) {
            throw buildBookManagementException(
                    BookManagementException.Code.BMS_003,
                    "BORROW_LIMIT_EXCEEDED",
                    HttpStatus.BAD_REQUEST
            );
        }

        Book book = bookRepository.findByIdForUpdate(bookId)
                .orElseThrow(() -> buildBookManagementException(
                        BookManagementException.Code.BMS_006,
                        "BOOK_NOT_FOUND",
                        HttpStatus.BAD_REQUEST
                ));

        if (book.getAvailableCopies() <= 0) {
            throw buildBookManagementException(
                    BookManagementException.Code.BMS_004,
                    "BOOK_NOT_AVAILABLE",
                    HttpStatus.BAD_REQUEST
            );
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        book.setAvailable(book.getAvailableCopies() > 0);
        bookRepository.save(book);

        BorrowRecord record = BorrowRecord.builder()
                .book(book)
                .borrower(borrower)
                .borrowDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(14))
                .active(true)
                .build();
        recordRepository.save(record);

        return BorrowRecordMapper.toDto(record);
    }


    @Transactional
    public BorrowRecordDto returned(BorrowAndReturnRequest req) {
        UUID borrowerId = req.getBorrowerId();
        UUID bookId = req.getBookId();

        BorrowRecord r = recordRepository.findActiveByBorrowerAndBook(borrowerId, bookId)
                .orElseThrow(() -> buildBookManagementException(BookManagementException.Code.BMS_005,"INVALID", HttpStatus.BAD_REQUEST));

        r.setReturnDate(LocalDate.now());
        r.setActive(false);

        long daysLate = ChronoUnit.DAYS.between(r.getDueDate(), r.getReturnDate());
        if (daysLate > 0) {
            double finePerDay = finePolicyRepository.findByCategory(r.getBook().getCategory())
                    .map(FinePolicy::getFinePerDay).orElse(DEFAULT_FINE_PER_DAY);
            r.setFineAmount(daysLate * finePerDay);
        } else {
            r.setFineAmount(0.0);
        }
        recordRepository.save(r);

        Book book = bookRepository.findByIdForUpdate(bookId).orElseThrow(() -> buildBookManagementException(BookManagementException.Code.BMS_006,"INVALID", HttpStatus.BAD_REQUEST));
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        book.setAvailable(true);
        bookRepository.save(book);

        return BorrowRecordMapper.toDto(r);
    }

    public java.util.List<com.sad.coder.dto.BorrowRecordDto> activeRecords() {
        return recordRepository.findActiveRecords().stream().map(BorrowRecordMapper::toDto).toList();
    }
}
