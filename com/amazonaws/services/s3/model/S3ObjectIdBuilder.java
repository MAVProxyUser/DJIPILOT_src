package com.amazonaws.services.s3.model;

import java.io.Serializable;

public final class S3ObjectIdBuilder implements Serializable {
    private String bucket;
    private String key;
    private String versionId;

    public S3ObjectIdBuilder() {
    }

    public S3ObjectIdBuilder(S3ObjectId s3ObjectId0) {
    }

    public S3ObjectId build() {
    }

    public String getBucket() {
    }

    public String getKey() {
    }

    public String getVersionId() {
    }

    public void setBucket(String s) {
    }

    public void setKey(String s) {
    }

    public void setVersionId(String s) {
    }

    public S3ObjectIdBuilder withBucket(String s) {
    }

    public S3ObjectIdBuilder withKey(String s) {
    }

    public S3ObjectIdBuilder withVersionId(String s) {
        this.versionId = s;
        return this;
    }
}

