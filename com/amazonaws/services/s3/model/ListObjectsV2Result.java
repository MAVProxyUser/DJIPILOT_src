package com.amazonaws.services.s3.model;

import java.util.List;

public class ListObjectsV2Result {
    private String bucketName;
    private List commonPrefixes;
    private String continuationToken;
    private String delimiter;
    private String encodingType;
    private boolean isTruncated;
    private int keyCount;
    private int maxKeys;
    private String nextContinuationToken;
    private List objectSummaries;
    private String prefix;
    private String startAfter;

    public String getBucketName() {
        return this.bucketName;
    }

    public List getCommonPrefixes() {
    }

    public String getContinuationToken() {
    }

    public String getDelimiter() {
    }

    public String getEncodingType() {
    }

    public int getKeyCount() {
    }

    public int getMaxKeys() {
    }

    public String getNextContinuationToken() {
        return this.nextContinuationToken;
    }

    public List getObjectSummaries() {
    }

    public String getPrefix() {
    }

    public String getStartAfter() {
    }

    public boolean isTruncated() {
    }

    public void setBucketName(String s) {
        this.bucketName = s;
    }

    public void setCommonPrefixes(List list0) {
    }

    public void setContinuationToken(String s) {
    }

    public void setDelimiter(String s) {
    }

    public void setEncodingType(String s) {
    }

    public void setKeyCount(int v) {
        this.keyCount = v;
    }

    public void setMaxKeys(int v) {
    }

    public void setNextContinuationToken(String s) {
    }

    public void setPrefix(String s) {
        this.prefix = s;
    }

    public void setStartAfter(String s) {
    }

    public void setTruncated(boolean z) {
    }
}

