package com.sad.coder.exception;

public interface IBaseException {

    String getType();
    void setType(String type);

    String getErrorCode();
    void setErrorCode(String errorCode);

    String getErrorDescription();
    void setErrorDescription(String errorDescription);

    String getInstance();
    void setInstance(String instance);

    String getTimestamp();
    void setTimestamp(String timestamp);

    int getStatus();
    void setStatus(int status);
}
