package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;

public class S3Object implements S3RequesterChargedResult, Closeable, Serializable {
    private String bucketName;
    private boolean isRequesterCharged;
    private String key;
    private ObjectMetadata metadata;
    private transient S3ObjectInputStream objectContent;
    private String redirectLocation;
    private Integer taggingCount;

    public S3Object() {
        this.key = null;
        this.bucketName = null;
        this.metadata = new ObjectMetadata();
    }

    @Override
    public void close() throws IOException {
    }

    public String getBucketName() {
    }

    public String getKey() {
    }

    public S3ObjectInputStream getObjectContent() {
        return this.objectContent;
    }

    public ObjectMetadata getObjectMetadata() {
    }

    public String getRedirectLocation() {
    }

    public Integer getTaggingCount() {
        return this.taggingCount;
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
    }

    public void setObjectContent(S3ObjectInputStream s3ObjectInputStream0) {
    }

    public void setObjectContent(InputStream inputStream0) {
    }

    public void setObjectMetadata(ObjectMetadata objectMetadata0) {
        this.metadata = objectMetadata0;
    }

    public void setRedirectLocation(String s) {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
        this.isRequesterCharged = z;
    }

    public void setTaggingCount(Integer integer0) {
    }

    @Override
    public String toString() {
    }
}

