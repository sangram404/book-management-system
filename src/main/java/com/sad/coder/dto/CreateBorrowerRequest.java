package com.sad.coder.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateBorrowerRequest {
    @NotBlank
    private String name;
    @NotBlank @Email
    private String email;
    private String membershipType;
}
