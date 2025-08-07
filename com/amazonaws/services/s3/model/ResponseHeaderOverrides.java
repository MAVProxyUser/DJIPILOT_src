package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class ResponseHeaderOverrides extends AmazonWebServiceRequest {
    private static final String[] PARAMETER_ORDER;
    public static final String RESPONSE_HEADER_CACHE_CONTROL;
    public static final String RESPONSE_HEADER_CONTENT_DISPOSITION;
    public static final String RESPONSE_HEADER_CONTENT_ENCODING;
    public static final String RESPONSE_HEADER_CONTENT_LANGUAGE;
    public static final String RESPONSE_HEADER_CONTENT_TYPE;
    public static final String RESPONSE_HEADER_EXPIRES;
    private String cacheControl;
    private String contentDisposition;
    private String contentEncoding;
    private String contentLanguage;
    private String contentType;
    private String expires;

    static {
    }

    public String getCacheControl() {
    }

    public String getContentDisposition() {
        return this.contentDisposition;
    }

    public String getContentEncoding() {
    }

    public String getContentLanguage() {
        return this.contentLanguage;
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getExpires() {
    }

    public void setCacheControl(String s) {
    }

    public void setContentDisposition(String s) {
    }

    public void setContentEncoding(String s) {
    }

    public void setContentLanguage(String s) {
    }

    public void setContentType(String s) {
    }

    public void setExpires(String s) {
    }

    public ResponseHeaderOverrides withCacheControl(String s) {
    }

    public ResponseHeaderOverrides withContentDisposition(String s) {
    }

    public ResponseHeaderOverrides withContentEncoding(String s) {
    }

    public ResponseHeaderOverrides withContentLanguage(String s) {
        this.setContentLanguage(s);
        return this;
    }

    public ResponseHeaderOverrides withContentType(String s) {
    }

    public ResponseHeaderOverrides withExpires(String s) {
    }
}

