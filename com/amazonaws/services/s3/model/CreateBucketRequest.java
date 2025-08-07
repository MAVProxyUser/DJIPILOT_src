package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class CreateBucketRequest extends AmazonWebServiceRequest implements S3AccelerateUnsupported {
    private AccessControlList accessControlList;
    private String bucketName;
    private CannedAccessControlList cannedAcl;
    private String region;

    public CreateBucketRequest(String s) {
        this(s, Region.US_Standard);
    }

    public CreateBucketRequest(String s, Region region0) {
    }

    public CreateBucketRequest(String s, String s1) {
    }

    public AccessControlList getAccessControlList() {
    }

    public String getBucketName() {
    }

    public CannedAccessControlList getCannedAcl() {
    }

    public String getRegion() {
    }

    public void setAccessControlList(AccessControlList accessControlList0) {
        this.accessControlList = accessControlList0;
    }

    public void setBucketName(String s) {
    }

    public void setCannedAcl(CannedAccessControlList cannedAccessControlList0) {
        this.cannedAcl = cannedAccessControlList0;
    }

    public void setRegion(String s) {
        this.region = s;
    }

    public CreateBucketRequest withAccessControlList(AccessControlList accessControlList0) {
    }

    public CreateBucketRequest withCannedAcl(CannedAccessControlList cannedAccessControlList0) {
    }
}

