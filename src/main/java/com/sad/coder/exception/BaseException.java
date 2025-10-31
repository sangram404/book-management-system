package com.sad.coder.exception;

import lombok.Getter;
import lombok.Setter;

/**
 * Base exception class for Book Management service.
 * Implements the standard error structure defined in IBookManagementException.
 */
public abstract class BaseException extends RuntimeException implements IBaseException {

    private static final long serialVersionUID = 1L;

    @Getter
    @Setter
    private String type;

    @Getter
    @Setter
    private String errorCode;

    @Getter
    @Setter
    private String errorDescription;

    @Getter
    @Setter
    private String instance;

    @Getter
    @Setter
    private int status;

    @Getter
    @Setter
    private String timestamp;

}
