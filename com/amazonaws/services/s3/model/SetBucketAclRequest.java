package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketAclRequest extends AmazonWebServiceRequest {
    private AccessControlList acl;
    private String bucketName;
    private CannedAccessControlList cannedAcl;

    public SetBucketAclRequest(String s, AccessControlList accessControlList0) {
    }

    public SetBucketAclRequest(String s, CannedAccessControlList cannedAccessControlList0) {
        this.bucketName = s;
        this.acl = null;
        this.cannedAcl = cannedAccessControlList0;
    }

    public AccessControlList getAcl() {
    }

    public String getBucketName() {
    }

    public CannedAccessControlList getCannedAcl() {
        return this.cannedAcl;
    }
}

