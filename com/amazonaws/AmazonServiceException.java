package com.amazonaws;

public class AmazonServiceException extends AmazonClientException {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ErrorType extends Enum {
        private static final ErrorType[] $VALUES;
        public static final enum ErrorType Client;
        public static final enum ErrorType Service;
        public static final enum ErrorType Unknown;

        static {
        }

        private ErrorType(String s, int v) {
            super(s, v);
        }

        public static ErrorType valueOf(String s) {
        }

        public static ErrorType[] values() {
        }
    }

    private String errorCode;
    private String errorMessage;
    private ErrorType errorType;
    private String requestId;
    private static final long serialVersionUID;
    private String serviceName;
    private int statusCode;

    public AmazonServiceException(String s) {
    }

    public AmazonServiceException(String s, Exception exception0) {
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
    }

    public ErrorType getErrorType() {
    }

    @Override
    public String getMessage() {
    }

    public String getRequestId() {
    }

    public String getServiceName() {
    }

    public int getStatusCode() {
    }

    public void setErrorCode(String s) {
    }

    public void setErrorMessage(String s) {
    }

    public void setErrorType(ErrorType amazonServiceException$ErrorType0) {
    }

    public void setRequestId(String s) {
    }

    public void setServiceName(String s) {
    }

    public void setStatusCode(int v) {
    }
}

