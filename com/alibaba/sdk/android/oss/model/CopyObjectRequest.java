package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CopyObjectRequest extends OSSRequest {
    private String boV;
    private ObjectMetadata boW;
    private String destinationBucketName;
    private String destinationKey;
    private List matchingETagConstraints;
    private Date modifiedSinceConstraint;
    private List nonmatchingEtagConstraints;
    private String sourceBucketName;
    private String sourceKey;
    private Date unmodifiedSinceConstraint;

    public CopyObjectRequest(String s, String s1, String s2, String s3) {
        this.matchingETagConstraints = new ArrayList();
        this.nonmatchingEtagConstraints = new ArrayList();
        this.setSourceBucketName(s);
        this.setSourceKey(s1);
        this.setDestinationBucketName(s2);
        this.setDestinationKey(s3);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectMetadata objectMetadata0) {
    }

    public String getDestinationBucketName() {
    }

    public String getDestinationKey() {
        return this.destinationKey;
    }

    public List getMatchingETagConstraints() {
    }

    public Date getModifiedSinceConstraint() {
    }

    public String getServerSideEncryption() {
    }

    public String getSourceBucketName() {
        return this.sourceBucketName;
    }

    public String getSourceKey() {
    }

    public Date getUnmodifiedSinceConstraint() {
    }

    public void setDestinationBucketName(String s) {
    }

    public void setDestinationKey(String s) {
    }

    public void setMatchingETagConstraints(List list0) {
        this.matchingETagConstraints.clear();
        if(list0 != null && !list0.isEmpty()) {
            this.matchingETagConstraints.addAll(list0);
        }
    }

    public void setModifiedSinceConstraint(Date date0) {
    }

    public void setNonmatchingETagConstraints(List list0) {
    }

    public void setServerSideEncryption(String s) {
    }

    public void setSourceBucketName(String s) {
    }

    public void setSourceKey(String s) {
    }

    public void setUnmodifiedSinceConstraint(Date date0) {
        this.unmodifiedSinceConstraint = date0;
    }

    public ObjectMetadata yD() {
    }

    public void yE() {
        this.matchingETagConstraints.clear();
    }

    public List yF() {
    }

    public void yG() {
    }
}

