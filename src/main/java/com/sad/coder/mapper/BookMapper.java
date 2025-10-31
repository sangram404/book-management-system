package com.sad.coder.mapper;

import com.sad.coder.dto.BookDto;
import com.sad.coder.entity.Book;

public final class BookMapper {
    public static BookDto toDto(Book b) {
        if (b == null) return null;
        return BookDto.builder()
                .id(b.getId())
                .title(b.getTitle())
                .author(b.getAuthor())
                .category(b.getCategory())
                .available(b.getAvailableCopies() > 0 && !b.isDeleted())
                .totalCopies(b.getTotalCopies())
                .availableCopies(b.getAvailableCopies())
                .build();
    }
}
