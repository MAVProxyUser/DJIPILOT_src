package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.internal.ObjectExpirationResult;
import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import com.amazonaws.services.s3.internal.S3VersionResult;
import com.amazonaws.services.s3.internal.SSEResultBase;
import java.io.Serializable;
import java.util.Date;

public class CopyObjectResult extends SSEResultBase implements ObjectExpirationResult, S3RequesterChargedResult, S3VersionResult, Serializable {
    private String etag;
    private Date expirationTime;
    private String expirationTimeRuleId;
    private boolean isRequesterCharged;
    private Date lastModifiedDate;
    private String versionId;

    public String getETag() {
        return this.etag;
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public Date getExpirationTime() {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public String getExpirationTimeRuleId() {
    }

    public Date getLastModifiedDate() {
    }

    @Override  // com.amazonaws.services.s3.internal.S3VersionResult
    public String getVersionId() {
        return this.versionId;
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
    }

    public void setETag(String s) {
        this.etag = s;
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public void setExpirationTime(Date date0) {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public void setExpirationTimeRuleId(String s) {
    }

    public void setLastModifiedDate(Date date0) {
        this.lastModifiedDate = date0;
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
        this.isRequesterCharged = z;
    }

    @Override  // com.amazonaws.services.s3.internal.S3VersionResult
    public void setVersionId(String s) {
    }
}

