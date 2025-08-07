package com.alibaba.sdk.android.oss.model;

public class ListObjectsRequest extends OSSRequest {
    private static final int bpy;
    private String bucketName;
    private String delimiter;
    private String encodingType;
    private String marker;
    private Integer maxKeys;
    private String prefix;

    public ListObjectsRequest() {
    }

    public ListObjectsRequest(String s) {
    }

    public ListObjectsRequest(String s, String s1, String s2, String s3, Integer integer0) {
    }

    public String getBucketName() {
    }

    public String getDelimiter() {
        return this.delimiter;
    }

    public String getEncodingType() {
        return this.encodingType;
    }

    public String getMarker() {
    }

    public Integer getMaxKeys() {
    }

    public String getPrefix() {
        return this.prefix;
    }

    public void setBucketName(String s) {
    }

    public void setDelimiter(String s) {
    }

    public void setEncodingType(String s) {
    }

    public void setMarker(String s) {
    }

    public void setMaxKeys(Integer integer0) {
        if(((int)integer0) >= 0 && ((int)integer0) <= 1000) {
            this.maxKeys = integer0;
            return;
        }
        throw new IllegalArgumentException("Maxkeys should less can not exceed 1000.");
    }

    public void setPrefix(String s) {
    }
}

