package com.sad.coder.dto;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowerDto {
    private UUID id;
    private String name;
    private String email;
    private String membershipType;
    private int maxBorrowLimit;
}
