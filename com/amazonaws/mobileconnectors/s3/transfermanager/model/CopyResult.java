package com.amazonaws.mobileconnectors.s3.transfermanager.model;

public class CopyResult {
    private String destinationBucketName;
    private String destinationKey;
    private String eTag;
    private String sourceBucketName;
    private String sourceKey;
    private String versionId;

    public String getDestinationBucketName() {
    }

    public String getDestinationKey() {
    }

    public String getETag() {
    }

    public String getSourceBucketName() {
    }

    public String getSourceKey() {
        return this.sourceKey;
    }

    public String getVersionId() {
    }

    public void setDestinationBucketName(String s) {
        this.destinationBucketName = s;
    }

    public void setDestinationKey(String s) {
    }

    public void setETag(String s) {
    }

    public void setSourceBucketName(String s) {
    }

    public void setSourceKey(String s) {
    }

    public void setVersionId(String s) {
        this.versionId = s;
    }
}

