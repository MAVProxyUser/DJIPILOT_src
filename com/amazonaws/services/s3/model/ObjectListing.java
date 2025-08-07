package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.List;

public class ObjectListing implements Serializable {
    private String bucketName;
    private List commonPrefixes;
    private String delimiter;
    private String encodingType;
    private boolean isTruncated;
    private String marker;
    private int maxKeys;
    private String nextMarker;
    private List objectSummaries;
    private String prefix;

    public String getBucketName() {
    }

    public List getCommonPrefixes() {
    }

    public String getDelimiter() {
        return this.delimiter;
    }

    public String getEncodingType() {
        return this.encodingType;
    }

    public String getMarker() {
    }

    public int getMaxKeys() {
    }

    public String getNextMarker() {
        return this.nextMarker;
    }

    public List getObjectSummaries() {
    }

    public String getPrefix() {
    }

    public boolean isTruncated() {
    }

    public void setBucketName(String s) {
    }

    public void setCommonPrefixes(List list0) {
    }

    public void setDelimiter(String s) {
        this.delimiter = s;
    }

    public void setEncodingType(String s) {
        this.encodingType = s;
    }

    public void setMarker(String s) {
    }

    public void setMaxKeys(int v) {
    }

    public void setNextMarker(String s) {
    }

    public void setPrefix(String s) {
    }

    public void setTruncated(boolean z) {
    }
}

