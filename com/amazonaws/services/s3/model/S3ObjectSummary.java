package com.amazonaws.services.s3.model;

import java.util.Date;

public class S3ObjectSummary {
    protected String bucketName;
    protected String eTag;
    protected String key;
    protected Date lastModified;
    protected Owner owner;
    protected long size;
    protected String storageClass;

    public String getBucketName() {
        return this.bucketName;
    }

    public String getETag() {
        return this.eTag;
    }

    public String getKey() {
    }

    public Date getLastModified() {
    }

    public Owner getOwner() {
    }

    public long getSize() {
        return this.size;
    }

    public String getStorageClass() {
        return this.storageClass;
    }

    public void setBucketName(String s) {
    }

    public void setETag(String s) {
        this.eTag = s;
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
        this.storageClass = s;
    }

    @Override
    public String toString() {
    }
}

