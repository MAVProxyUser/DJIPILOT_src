package com.alibaba.sdk.android.oss.model;

import java.util.List;

public class ListPartsResult extends OSSResult {
    private int bpB;
    private int bpC;
    private int bpD;
    private String bucketName;
    private boolean isTruncated;
    private String key;
    private List parts;
    private String storageClass;
    private String uploadId;

    public String getBucketName() {
    }

    public String getKey() {
    }

    public List getParts() {
    }

    public String getStorageClass() {
    }

    public String getUploadId() {
    }

    public boolean isTruncated() {
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
    }

    public void setMaxParts(int v) {
    }

    public void setNextPartNumberMarker(int v) {
    }

    public void setPartNumberMarker(int v) {
    }

    public void setParts(List list0) {
    }

    public void setStorageClass(String s) {
    }

    public void setTruncated(boolean z) {
        this.isTruncated = z;
    }

    public void setUploadId(String s) {
        this.uploadId = s;
    }

    public int zj() {
    }

    public int zk() {
    }

    public int zl() {
    }
}

