package com.alibaba.sdk.android.oss;

public class ServiceException extends Exception {
    private String errorCode;
    private String hostId;
    private String partEtag;
    private String partNumber;
    private String rawMessage;
    private String requestId;
    private static final long serialVersionUID;
    private int statusCode;

    public ServiceException(int v, String s, String s1, String s2, String s3, String s4) {
    }

    public String getErrorCode() {
    }

    public String getHostId() {
    }

    public String getPartEtag() {
    }

    public String getPartNumber() {
    }

    public String getRawMessage() {
        return this.rawMessage;
    }

    public String getRequestId() {
    }

    public int getStatusCode() {
    }

    public void setPartEtag(String s) {
    }

    public void setPartNumber(String s) {
    }

    @Override
    public String toString() {
    }
}

