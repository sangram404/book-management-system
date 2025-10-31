package com.sad.coder.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvailabilitySummaryDto {
    private String category;
    private long available;
    private long total;
}
