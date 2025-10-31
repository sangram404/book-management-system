package com.sad.coder.exception;

import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.EnumMap;
import java.util.Map;

public class BookManagementException extends BaseException {

    private static final long serialVersionUID = 1L;

    private static final Map<Code, String> eBookManagement = new EnumMap<>(Code.class);

    static {
        eBookManagement.put(Code.BMS_001, "totalCopies cannot be negative");
        eBookManagement.put(Code.BMS_002, "Cannot delete: active borrow records exist for this book.");
        eBookManagement.put(Code.BMS_003, "Borrow limit reached");
        eBookManagement.put(Code.BMS_004, "No copies available");
        eBookManagement.put(Code.BMS_005, "No active borrow record");
        eBookManagement.put(Code.BMS_006, "Book not found");
        eBookManagement.put(Code.BMS_007, "Borrower not found");
        eBookManagement.put(Code.BMS_008, "Borrower already has this book");
    }

    private String errorCode;
    private String errorDescription;

    private BookManagementException() {
    }

    public static BookManagementException getBookManagementExceptionInstance() {
        return new BookManagementException();
    }

    @Override
    public String getErrorCode() {
        return this.errorCode;
    }

    @Override
    public String getErrorDescription() {
        return this.errorDescription;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public void setErrorDescription(String errorDescription) {
        this.errorDescription = errorDescription;
    }

    public String getBookManagementMessage(Code code) {
        return eBookManagement.get(code);
    }

    public static BookManagementException create(Code code, String type, int status) {
        BookManagementException exception = getBookManagementExceptionInstance();
        exception.setType(type);
        exception.setErrorCode(code.toString());
        exception.setErrorDescription(exception.getBookManagementMessage(code));
        exception.setStatus(status);
        exception.setTimestamp(DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(ZonedDateTime.now()));
        return exception;
    }

    public static BookManagementException buildBookManagementException(
            BookManagementException.Code code,
            String type,
            HttpStatus status
    ) {
        return buildBookManagementException(code, type, status, null);
    }

    public static BookManagementException buildBookManagementException(
            BookManagementException.Code code,
            String type,
            HttpStatus status,
            Exception cause
    ) {
        BookManagementException exception = BookManagementException.getBookManagementExceptionInstance();
        exception.setType(type);
        exception.setErrorCode(code.toString());
        exception.setErrorDescription(exception.getBookManagementMessage(code));
        exception.setStatus(status.value());
        exception.setTimestamp(DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(ZonedDateTime.now()));

        if (cause != null) {
            exception.initCause(cause);
        }
        throw exception;
    }

    /**
     * Enum containing predefined Book Management error codes.
     */
    public enum Code {
        BMS_001,
        BMS_002,
        BMS_003,
        BMS_004,
        BMS_005,
        BMS_006,
        BMS_007,
        BMS_008;

        @Override
        public String toString() {
            return this.name().replace('_', '-');
        }
    }
}
