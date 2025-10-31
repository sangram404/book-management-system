package com.sad.coder.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FinePolicyRequest {

    @NotBlank(message = "Category is required")
    private String category;

    @DecimalMin(value = "0.1", message = "Fine per day must be greater than 0")
    private double finePerDay;
}
