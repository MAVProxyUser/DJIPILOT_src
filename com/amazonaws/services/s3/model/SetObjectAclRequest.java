package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class SetObjectAclRequest extends AmazonWebServiceRequest implements Serializable {
    private final AccessControlList acl;
    private final String bucketName;
    private final CannedAccessControlList cannedAcl;
    private boolean isRequesterPays;
    private final String key;
    private final String versionId;

    public SetObjectAclRequest(String s, String s1, AccessControlList accessControlList0) {
        this.bucketName = s;
        this.key = s1;
        this.versionId = null;
        this.acl = accessControlList0;
        this.cannedAcl = null;
    }

    public SetObjectAclRequest(String s, String s1, CannedAccessControlList cannedAccessControlList0) {
    }

    public SetObjectAclRequest(String s, String s1, String s2, AccessControlList accessControlList0) {
    }

    public SetObjectAclRequest(String s, String s1, String s2, CannedAccessControlList cannedAccessControlList0) {
    }

    public AccessControlList getAcl() {
    }

    public String getBucketName() {
    }

    public CannedAccessControlList getCannedAcl() {
    }

    public String getKey() {
    }

    public String getVersionId() {
    }

    public boolean isRequesterPays() {
    }

    public void setRequesterPays(boolean z) {
    }

    public SetObjectAclRequest withRequesterPays(boolean z) {
    }
}

