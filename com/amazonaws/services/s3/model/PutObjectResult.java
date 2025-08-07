package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.internal.ObjectExpirationResult;
import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import com.amazonaws.services.s3.internal.S3VersionResult;
import com.amazonaws.services.s3.internal.SSEResultBase;
import java.util.Date;

public class PutObjectResult extends SSEResultBase implements ObjectExpirationResult, S3RequesterChargedResult, S3VersionResult {
    private String contentMd5;
    private String eTag;
    private Date expirationTime;
    private String expirationTimeRuleId;
    private boolean isRequesterCharged;
    private ObjectMetadata metadata;
    private String versionId;

    public String getContentMd5() {
    }

    public String getETag() {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public Date getExpirationTime() {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public String getExpirationTimeRuleId() {
    }

    public ObjectMetadata getMetadata() {
    }

    @Override  // com.amazonaws.services.s3.internal.S3VersionResult
    public String getVersionId() {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
        return this.isRequesterCharged;
    }

    public void setContentMd5(String s) {
        this.contentMd5 = s;
    }

    public void setETag(String s) {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public void setExpirationTime(Date date0) {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public void setExpirationTimeRuleId(String s) {
    }

    public void setMetadata(ObjectMetadata objectMetadata0) {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
    }

    @Override  // com.amazonaws.services.s3.internal.S3VersionResult
    public void setVersionId(String s) {
    }
}

