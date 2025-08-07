package com.amazonaws.services.s3.model;

import java.util.ArrayList;
import java.util.List;

public class MultipartUploadListing {
    private String bucketName;
    private List commonPrefixes;
    private String delimiter;
    private String encodingType;
    private boolean isTruncated;
    private String keyMarker;
    private int maxUploads;
    private List multipartUploads;
    private String nextKeyMarker;
    private String nextUploadIdMarker;
    private String prefix;
    private String uploadIdMarker;

    public MultipartUploadListing() {
        this.commonPrefixes = new ArrayList();
    }

    public String getBucketName() {
    }

    public List getCommonPrefixes() {
    }

    public String getDelimiter() {
    }

    public String getEncodingType() {
    }

    public String getKeyMarker() {
    }

    public int getMaxUploads() {
    }

    public List getMultipartUploads() {
    }

    public String getNextKeyMarker() {
    }

    public String getNextUploadIdMarker() {
    }

    public String getPrefix() {
    }

    public String getUploadIdMarker() {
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
    }

    public void setKeyMarker(String s) {
        this.keyMarker = s;
    }

    public void setMaxUploads(int v) {
    }

    public void setMultipartUploads(List list0) {
    }

    public void setNextKeyMarker(String s) {
    }

    public void setNextUploadIdMarker(String s) {
    }

    public void setPrefix(String s) {
        this.prefix = s;
    }

    public void setTruncated(boolean z) {
    }

    public void setUploadIdMarker(String s) {
    }
}

