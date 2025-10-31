package com.sad.coder.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowAndReturnRequest {
    @NotNull
    private UUID borrowerId;
    @NotNull
    private UUID bookId;
}
