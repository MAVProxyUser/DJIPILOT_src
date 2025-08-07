package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.internal.ObjectExpirationResult;
import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import com.amazonaws.services.s3.internal.SSEResultBase;
import java.io.Serializable;
import java.util.Date;

public class CompleteMultipartUploadResult extends SSEResultBase implements ObjectExpirationResult, S3RequesterChargedResult, Serializable {
    private String bucketName;
    private String eTag;
    private Date expirationTime;
    private String expirationTimeRuleId;
    private boolean isRequesterCharged;
    private String key;
    private String location;
    private String versionId;

    public String getBucketName() {
        return this.bucketName;
    }

    public String getETag() {
        return this.eTag;
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public Date getExpirationTime() {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public String getExpirationTimeRuleId() {
    }

    public String getKey() {
    }

    public String getLocation() {
        return this.location;
    }

    public String getVersionId() {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
    }

    public void setBucketName(String s) {
        this.bucketName = s;
    }

    public void setETag(String s) {
        this.eTag = s;
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public void setExpirationTime(Date date0) {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public void setExpirationTimeRuleId(String s) {
    }

    public void setKey(String s) {
        this.key = s;
    }

    public void setLocation(String s) {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
    }

    public void setVersionId(String s) {
    }
}

