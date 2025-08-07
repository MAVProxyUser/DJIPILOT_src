package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class ListObjectsV2Request extends AmazonWebServiceRequest {
    private String bucketName;
    private String continuationToken;
    private String delimiter;
    private String encodingType;
    private boolean fetchOwner;
    private boolean isRequesterPays;
    private Integer maxKeys;
    private String prefix;
    private String startAfter;

    public String getBucketName() {
    }

    public String getContinuationToken() {
        return this.continuationToken;
    }

    public String getDelimiter() {
    }

    public String getEncodingType() {
    }

    public Integer getMaxKeys() {
    }

    public String getPrefix() {
    }

    public String getStartAfter() {
    }

    public boolean isFetchOwner() {
    }

    public boolean isRequesterPays() {
    }

    public void setBucketName(String s) {
    }

    public void setContinuationToken(String s) {
    }

    public void setDelimiter(String s) {
    }

    public void setEncodingType(String s) {
    }

    public void setFetchOwner(boolean z) {
        this.fetchOwner = z;
    }

    public void setMaxKeys(Integer integer0) {
        this.maxKeys = integer0;
    }

    public void setPrefix(String s) {
        this.prefix = s;
    }

    public void setRequesterPays(boolean z) {
        this.isRequesterPays = z;
    }

    public void setStartAfter(String s) {
    }

    public ListObjectsV2Request withBucketName(String s) {
    }

    public ListObjectsV2Request withContinuationToken(String s) {
        this.setContinuationToken(s);
        return this;
    }

    public ListObjectsV2Request withDelimiter(String s) {
        this.setDelimiter(s);
        return this;
    }

    public ListObjectsV2Request withEncodingType(String s) {
    }

    public ListObjectsV2Request withFetchOwner(boolean z) {
    }

    public ListObjectsV2Request withMaxKeys(Integer integer0) {
        this.setMaxKeys(integer0);
        return this;
    }

    public ListObjectsV2Request withPrefix(String s) {
    }

    public ListObjectsV2Request withRequesterPays(boolean z) {
    }

    public ListObjectsV2Request withStartAfter(String s) {
    }
}

