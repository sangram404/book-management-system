package com.sad.coder.dto;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowerActivityDto {
    private UUID borrowerId;
    private String name;
    private Long totalBorrowed;
    private Long overdueCount;
    private Double totalFines;
}
