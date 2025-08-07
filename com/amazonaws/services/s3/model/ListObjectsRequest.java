package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class ListObjectsRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private String delimiter;
    private String encodingType;
    private boolean isRequesterPays;
    private String marker;
    private Integer maxKeys;
    private String prefix;

    public ListObjectsRequest() {
    }

    public ListObjectsRequest(String s, String s1, String s2, String s3, Integer integer0) {
        this.setBucketName(s);
        this.setPrefix(s1);
        this.setMarker(s2);
        this.setDelimiter(s3);
        this.setMaxKeys(integer0);
    }

    public String getBucketName() {
    }

    public String getDelimiter() {
    }

    public String getEncodingType() {
    }

    public String getMarker() {
    }

    public Integer getMaxKeys() {
    }

    public String getPrefix() {
        return this.prefix;
    }

    public boolean isRequesterPays() {
    }

    public void setBucketName(String s) {
    }

    public void setDelimiter(String s) {
    }

    public void setEncodingType(String s) {
        this.encodingType = s;
    }

    public void setMarker(String s) {
    }

    public void setMaxKeys(Integer integer0) {
    }

    public void setPrefix(String s) {
        this.prefix = s;
    }

    public void setRequesterPays(boolean z) {
    }

    public ListObjectsRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }

    public ListObjectsRequest withDelimiter(String s) {
        this.setDelimiter(s);
        return this;
    }

    public ListObjectsRequest withEncodingType(String s) {
        this.setEncodingType(s);
        return this;
    }

    public ListObjectsRequest withMarker(String s) {
    }

    public ListObjectsRequest withMaxKeys(Integer integer0) {
    }

    public ListObjectsRequest withPrefix(String s) {
    }

    public ListObjectsRequest withRequesterPays(boolean z) {
        this.setRequesterPays(z);
        return this;
    }
}

