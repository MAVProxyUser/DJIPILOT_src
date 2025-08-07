package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class ListMultipartUploadsRequest extends AmazonWebServiceRequest {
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
    }

    public Integer getMaxUploads() {
    }

    public String getPrefix() {
    }

    public String getUploadIdMarker() {
        return this.uploadIdMarker;
    }

    public void setBucketName(String s) {
    }

    public void setDelimiter(String s) {
    }

    public void setEncodingType(String s) {
        this.encodingType = s;
    }

    public void setKeyMarker(String s) {
    }

    public void setMaxUploads(Integer integer0) {
    }

    public void setPrefix(String s) {
    }

    public void setUploadIdMarker(String s) {
    }

    public ListMultipartUploadsRequest withBucketName(String s) {
    }

    public ListMultipartUploadsRequest withDelimiter(String s) {
    }

    public ListMultipartUploadsRequest withEncodingType(String s) {
    }

    public ListMultipartUploadsRequest withKeyMarker(String s) {
    }

    public ListMultipartUploadsRequest withMaxUploads(int v) {
    }

    public ListMultipartUploadsRequest withPrefix(String s) {
    }

    public ListMultipartUploadsRequest withUploadIdMarker(String s) {
    }
}

