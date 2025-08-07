package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class ListVersionsRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private String delimiter;
    private String encodingType;
    private String keyMarker;
    private Integer maxResults;
    private String prefix;
    private String versionIdMarker;

    public ListVersionsRequest() {
    }

    public ListVersionsRequest(String s, String s1, String s2, String s3, String s4, Integer integer0) {
    }

    public String getBucketName() {
    }

    public String getDelimiter() {
    }

    public String getEncodingType() {
    }

    public String getKeyMarker() {
    }

    public Integer getMaxResults() {
        return this.maxResults;
    }

    public String getPrefix() {
    }

    public String getVersionIdMarker() {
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

    public void setMaxResults(Integer integer0) {
    }

    public void setPrefix(String s) {
    }

    public void setVersionIdMarker(String s) {
    }

    public ListVersionsRequest withBucketName(String s) {
    }

    public ListVersionsRequest withDelimiter(String s) {
    }

    public ListVersionsRequest withEncodingType(String s) {
    }

    public ListVersionsRequest withKeyMarker(String s) {
    }

    public ListVersionsRequest withMaxResults(Integer integer0) {
    }

    public ListVersionsRequest withPrefix(String s) {
    }

    public ListVersionsRequest withVersionIdMarker(String s) {
        this.setVersionIdMarker(s);
        return this;
    }
}

