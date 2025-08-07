package com.alibaba.sdk.android.oss.model;

public class ListPartsRequest extends OSSRequest {
    private String boy;
    private String bucketName;
    private Integer maxParts;
    private Integer partNumberMarker;
    private String uploadId;

    public ListPartsRequest(String s, String s1, String s2) {
        this.setBucketName(s);
        this.Uuuu(s1);
        this.setUploadId(s2);
    }

    public void Uuuu(String s) {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public Integer getMaxParts() {
    }

    public Integer getPartNumberMarker() {
    }

    public String getUploadId() {
    }

    public void setBucketName(String s) {
    }

    public void setMaxParts(int v) {
        this.maxParts = v;
    }

    public void setPartNumberMarker(Integer integer0) {
        this.partNumberMarker = integer0;
    }

    public void setUploadId(String s) {
    }

    public String yl() {
    }
}

