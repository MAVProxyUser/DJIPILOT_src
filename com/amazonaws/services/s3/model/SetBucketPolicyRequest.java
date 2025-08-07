package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketPolicyRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private String policyText;

    public SetBucketPolicyRequest(String s, String s1) {
    }

    public String getBucketName() {
    }

    public String getPolicyText() {
        return this.policyText;
    }

    public void setBucketName(String s) {
    }

    public void setPolicyText(String s) {
        this.policyText = s;
    }

    public SetBucketPolicyRequest withBucketName(String s) {
    }

    public SetBucketPolicyRequest withPolicyText(String s) {
    }
}

