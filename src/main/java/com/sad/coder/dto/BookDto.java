package com.sad.coder.dto;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookDto {
    private UUID id;
    private String title;
    private String author;
    private String category;
    private boolean available;
    private int totalCopies;
    private int availableCopies;
}
