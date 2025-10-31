package com.sad.coder.dto;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TopBorrowedDto {
    private UUID bookId;
    private String title;
    private Long borrowCount;
}
