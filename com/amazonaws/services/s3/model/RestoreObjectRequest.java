package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class RestoreObjectRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private int expirationInDays;
    private boolean isRequesterPays;
    private String key;
    private String versionId;

    public RestoreObjectRequest(String s, String s1) {
    }

    public RestoreObjectRequest(String s, String s1, int v) {
    }

    public String getBucketName() {
    }

    public int getExpirationInDays() {
    }

    public String getKey() {
    }

    public String getVersionId() {
    }

    public boolean isRequesterPays() {
    }

    public void setBucketName(String s) {
        this.bucketName = s;
    }

    public void setExpirationInDays(int v) {
    }

    public void setKey(String s) {
    }

    public void setRequesterPays(boolean z) {
        this.isRequesterPays = z;
    }

    public void setVersionId(String s) {
    }

    public RestoreObjectRequest withBucketName(String s) {
    }

    public RestoreObjectRequest withExpirationInDays(int v) {
    }

    public RestoreObjectRequest withKey(String s) {
    }

    public RestoreObjectRequest withRequesterPays(boolean z) {
    }

    public RestoreObjectRequest withVersionId(String s) {
    }
}

