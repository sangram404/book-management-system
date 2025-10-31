package com.sad.coder.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateBookRequest {
    @NotBlank
    private String title;
    @NotBlank
    private String author;
    private String category;
    @Min(0)
    private Integer totalCopies;
}
