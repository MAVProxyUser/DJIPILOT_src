package com.amazonaws.services.s3.model;

import java.util.List;

public class VersionListing {
    private String bucketName;
    private List commonPrefixes;
    private String delimiter;
    private String encodingType;
    private boolean isTruncated;
    private String keyMarker;
    private int maxKeys;
    private String nextKeyMarker;
    private String nextVersionIdMarker;
    private String prefix;
    private String versionIdMarker;
    private List versionSummaries;

    public String getBucketName() {
    }

    public List getCommonPrefixes() {
        return this.commonPrefixes;
    }

    public String getDelimiter() {
    }

    public String getEncodingType() {
    }

    public String getKeyMarker() {
        return this.keyMarker;
    }

    public int getMaxKeys() {
    }

    public String getNextKeyMarker() {
    }

    public String getNextVersionIdMarker() {
    }

    public String getPrefix() {
    }

    public String getVersionIdMarker() {
    }

    public List getVersionSummaries() {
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

    public void setKeyMarker(String s) {
    }

    public void setMaxKeys(int v) {
    }

    public void setNextKeyMarker(String s) {
    }

    public void setNextVersionIdMarker(String s) {
    }

    public void setPrefix(String s) {
        this.prefix = s;
    }

    public void setTruncated(boolean z) {
        this.isTruncated = z;
    }

    public void setVersionIdMarker(String s) {
    }

    public void setVersionSummaries(List list0) {
        this.versionSummaries = list0;
    }
}

