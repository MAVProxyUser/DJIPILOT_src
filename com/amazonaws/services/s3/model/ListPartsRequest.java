package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class ListPartsRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private String encodingType;
    private boolean isRequesterPays;
    private String key;
    private Integer maxParts;
    private Integer partNumberMarker;
    private String uploadId;

    public ListPartsRequest(String s, String s1, String s2) {
    }

    public String getBucketName() {
    }

    public String getEncodingType() {
    }

    public String getKey() {
    }

    public Integer getMaxParts() {
    }

    public Integer getPartNumberMarker() {
    }

    public String getUploadId() {
    }

    public boolean isRequesterPays() {
    }

    public void setBucketName(String s) {
    }

    public void setEncodingType(String s) {
    }

    public void setKey(String s) {
    }

    public void setMaxParts(int v) {
        this.maxParts = v;
    }

    public void setPartNumberMarker(Integer integer0) {
    }

    public void setRequesterPays(boolean z) {
    }

    public void setUploadId(String s) {
    }

    public ListPartsRequest withBucketName(String s) {
    }

    public ListPartsRequest withEncodingType(String s) {
    }

    public ListPartsRequest withKey(String s) {
    }

    public ListPartsRequest withMaxParts(int v) {
        this.maxParts = v;
        return this;
    }

    public ListPartsRequest withPartNumberMarker(Integer integer0) {
    }

    public ListPartsRequest withRequesterPays(boolean z) {
    }

    public ListPartsRequest withUploadId(String s) {
    }
}

