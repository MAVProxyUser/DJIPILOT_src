package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class AbortMultipartUploadRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private boolean isRequesterPays;
    private String key;
    private String uploadId;

    public AbortMultipartUploadRequest(String s, String s1, String s2) {
    }

    public String getBucketName() {
    }

    public String getKey() {
    }

    public String getUploadId() {
    }

    public boolean isRequesterPays() {
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
    }

    public void setRequesterPays(boolean z) {
        this.isRequesterPays = z;
    }

    public void setUploadId(String s) {
    }

    public AbortMultipartUploadRequest withBucketName(String s) {
    }

    public AbortMultipartUploadRequest withKey(String s) {
    }

    public AbortMultipartUploadRequest withRequesterPays(boolean z) {
        this.setRequesterPays(z);
        return this;
    }

    public AbortMultipartUploadRequest withUploadId(String s) {
    }
}

