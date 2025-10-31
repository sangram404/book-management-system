package com.sad.coder.exception;

import com.sad.coder.dto.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.MethodArgumentNotValidException;

import jakarta.servlet.http.HttpServletRequest;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BookManagementException.class)
    public ResponseEntity<ErrorResponse> handleBookManagementException(
            BookManagementException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = new ErrorResponse(
                ex.getType(),
                ex.getErrorCode(),
                ex.getErrorDescription(),
                request.getRequestURI(),
                ex.getStatus(),
                DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(ZonedDateTime.now())
        );
        return ResponseEntity.status(ex.getStatus()).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        String description = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .findFirst()
                .orElse("Invalid input");

        ErrorResponse response = new ErrorResponse(
                "INVALID",
                "VALIDATION_ERROR",
                description,
                request.getRequestURI(),
                HttpStatus.BAD_REQUEST.value(),
                DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(ZonedDateTime.now())
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex,
            HttpServletRequest request
    ) {
        ErrorResponse response = new ErrorResponse(
                "INVALID",
                "TYPE_MISMATCH",
                "Parameter '" + ex.getName() + "' should be of type " + ex.getRequiredType().getSimpleName(),
                request.getRequestURI(),
                HttpStatus.BAD_REQUEST.value(),
                DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(ZonedDateTime.now())
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleInternal(
            Exception ex,
            HttpServletRequest request
    ) {
        log.error(ex.getMessage());
        log.error(Arrays.toString(ex.getStackTrace()));
        ErrorResponse response = new ErrorResponse(
                "INTERNAL-SERVER-ERROR",
                "INTERNAL_ERROR",
                ex.getMessage() != null ? ex.getMessage() : "Unexpected server error",
                request.getRequestURI(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(ZonedDateTime.now())
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
