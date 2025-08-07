package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetObjectAclRequest extends AmazonWebServiceRequest implements Serializable {
    private boolean isRequesterPays;
    private S3ObjectIdBuilder s3ObjectIdBuilder;

    public GetObjectAclRequest(String s, String s1) {
    }

    public GetObjectAclRequest(String s, String s1, String s2) {
    }

    public String getBucketName() {
    }

    public String getKey() {
    }

    public String getVersionId() {
    }

    public boolean isRequesterPays() {
        return this.isRequesterPays;
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
    }

    public void setRequesterPays(boolean z) {
    }

    public void setVersionId(String s) {
    }

    public GetObjectAclRequest withBucket(String s) {
        this.setBucketName(s);
        return this;
    }

    public GetObjectAclRequest withKey(String s) {
    }

    public GetObjectAclRequest withRequesterPays(boolean z) {
    }

    public GetObjectAclRequest withVersionId(String s) {
        this.setVersionId(s);
        return this;
    }
}

