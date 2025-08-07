package com.alibaba.sdk.android.oss.model;

public class ListMultipartUploadsRequest extends OSSRequest {
    private String bucketName;
    private String delimiter;
    private String encodingType;
    private String keyMarker;
    private Integer maxUploads;
    private String prefix;
    private String uploadIdMarker;

    public ListMultipartUploadsRequest(String s) {
    }

    public String getBucketName() {
    }

    public String getDelimiter() {
    }

    public String getEncodingType() {
    }

    public String getKeyMarker() {
        return this.keyMarker;
    }

    public Integer getMaxUploads() {
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getUploadIdMarker() {
        return this.uploadIdMarker;
    }

    public void setDelimiter(String s) {
    }

    public void setEncodingType(String s) {
    }

    public void setKeyMarker(String s) {
        this.keyMarker = s;
    }

    public void setMaxUploads(Integer integer0) {
    }

    public void setPrefix(String s) {
        this.prefix = s;
    }

    public void setUploadIdMarker(String s) {
        this.uploadIdMarker = s;
    }
}

