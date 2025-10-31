package com.sad.coder.mapper;

import com.sad.coder.dto.BorrowRecordDto;
import com.sad.coder.entity.BorrowRecord;

public final class BorrowRecordMapper {
    public static BorrowRecordDto toDto(BorrowRecord r) {
        if (r == null) return null;
        return BorrowRecordDto.builder()
                .id(r.getId())
                .bookId(r.getBook() != null ? r.getBook().getId() : null)
                .borrowerId(r.getBorrower() != null ? r.getBorrower().getId() : null)
                .borrowDate(r.getBorrowDate())
                .dueDate(r.getDueDate())
                .returnDate(r.getReturnDate())
                .fineAmount(r.getFineAmount())
                .active(r.isActive())
                .build();
    }
}
