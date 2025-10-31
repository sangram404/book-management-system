package com.sad.coder.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private String type;
    private String errorCode;
    private String errorDescription;
    private String instance;
    private int status;
    private String timestamp;
}
