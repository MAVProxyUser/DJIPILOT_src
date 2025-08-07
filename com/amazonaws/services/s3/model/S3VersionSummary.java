package com.amazonaws.services.s3.model;

import java.util.Date;

public class S3VersionSummary {
    protected String bucketName;
    private String eTag;
    private boolean isDeleteMarker;
    private boolean isLatest;
    private String key;
    private Date lastModified;
    private Owner owner;
    private long size;
    private String storageClass;
    private String versionId;

    public String getBucketName() {
    }

    public String getETag() {
    }

    public String getKey() {
    }

    public Date getLastModified() {
    }

    public Owner getOwner() {
    }

    public long getSize() {
    }

    public String getStorageClass() {
    }

    public String getVersionId() {
    }

    public boolean isDeleteMarker() {
    }

    public boolean isLatest() {
    }

    public void setBucketName(String s) {
    }

    public void setETag(String s) {
        this.eTag = s;
    }

    public void setIsDeleteMarker(boolean z) {
    }

    public void setIsLatest(boolean z) {
    }

    public void setKey(String s) {
    }

    public void setLastModified(Date date0) {
    }

    public void setOwner(Owner owner0) {
    }

    public void setSize(long v) {
        this.size = v;
    }

    public void setStorageClass(String s) {
    }

    public void setVersionId(String s) {
        this.versionId = s;
    }
}

