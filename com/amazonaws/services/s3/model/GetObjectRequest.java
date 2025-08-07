package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.event.ProgressListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class GetObjectRequest extends AmazonWebServiceRequest implements SSECustomerKeyProvider, Serializable {
    private ProgressListener generalProgressListener;
    private boolean isRequesterPays;
    private List matchingETagConstraints;
    private Date modifiedSinceConstraint;
    private List nonmatchingEtagConstraints;
    private Integer partNumber;
    private long[] range;
    private ResponseHeaderOverrides responseHeaders;
    private S3ObjectIdBuilder s3ObjectIdBuilder;
    private SSECustomerKey sseCustomerKey;
    private Date unmodifiedSinceConstraint;

    public GetObjectRequest(S3ObjectId s3ObjectId0) {
    }

    public GetObjectRequest(String s, String s1) {
    }

    public GetObjectRequest(String s, String s1, String s2) {
        this.s3ObjectIdBuilder = new S3ObjectIdBuilder();
        this.matchingETagConstraints = new ArrayList();
        this.nonmatchingEtagConstraints = new ArrayList();
        this.setBucketName(s);
        this.setKey(s1);
        this.setVersionId(s2);
    }

    public GetObjectRequest(String s, String s1, boolean z) {
    }

    public String getBucketName() {
    }

    @Override  // com.amazonaws.AmazonWebServiceRequest
    public ProgressListener getGeneralProgressListener() {
    }

    public String getKey() {
        return this.s3ObjectIdBuilder.getKey();
    }

    public List getMatchingETagConstraints() {
    }

    public Date getModifiedSinceConstraint() {
    }

    public List getNonmatchingETagConstraints() {
    }

    public Integer getPartNumber() {
        return this.partNumber;
    }

    @Deprecated
    public com.amazonaws.services.s3.model.ProgressListener getProgressListener() {
        return (this.generalProgressListener instanceof LegacyS3ProgressListener) ? ((LegacyS3ProgressListener)this.generalProgressListener).unwrap() : null;
    }

    public long[] getRange() {
        return this.range == null ? null : ((long[])this.range.clone());
    }

    public ResponseHeaderOverrides getResponseHeaders() {
    }

    public S3ObjectId getS3ObjectId() {
    }

    @Override  // com.amazonaws.services.s3.model.SSECustomerKeyProvider
    public SSECustomerKey getSSECustomerKey() {
    }

    public Date getUnmodifiedSinceConstraint() {
    }

    public String getVersionId() {
    }

    public boolean isRequesterPays() {
    }

    public void setBucketName(String s) {
    }

    @Override  // com.amazonaws.AmazonWebServiceRequest
    public void setGeneralProgressListener(ProgressListener progressListener0) {
    }

    public void setKey(String s) {
    }

    public void setMatchingETagConstraints(List list0) {
    }

    public void setModifiedSinceConstraint(Date date0) {
    }

    public void setNonmatchingETagConstraints(List list0) {
        this.nonmatchingEtagConstraints = list0;
    }

    public void setPartNumber(Integer integer0) {
        this.partNumber = integer0;
    }

    public void setProgressListener(com.amazonaws.services.s3.model.ProgressListener progressListener0) {
    }

    public void setRange(long v) {
    }

    public void setRange(long v, long v1) {
    }

    public void setRequesterPays(boolean z) {
    }

    public void setResponseHeaders(ResponseHeaderOverrides responseHeaderOverrides0) {
    }

    public void setS3ObjectId(S3ObjectId s3ObjectId0) {
    }

    public void setSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public void setUnmodifiedSinceConstraint(Date date0) {
    }

    public void setVersionId(String s) {
    }

    public GetObjectRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }

    @Override  // com.amazonaws.AmazonWebServiceRequest
    public AmazonWebServiceRequest withGeneralProgressListener(ProgressListener progressListener0) {
    }

    public GetObjectRequest withGeneralProgressListener(ProgressListener progressListener0) {
    }

    public GetObjectRequest withKey(String s) {
    }

    public GetObjectRequest withMatchingETagConstraint(String s) {
    }

    public GetObjectRequest withModifiedSinceConstraint(Date date0) {
        this.setModifiedSinceConstraint(date0);
        return this;
    }

    public GetObjectRequest withNonmatchingETagConstraint(String s) {
    }

    public GetObjectRequest withPartNumber(Integer integer0) {
    }

    public GetObjectRequest withProgressListener(com.amazonaws.services.s3.model.ProgressListener progressListener0) {
    }

    public GetObjectRequest withRange(long v) {
    }

    public GetObjectRequest withRange(long v, long v1) {
    }

    public GetObjectRequest withRequesterPays(boolean z) {
    }

    public GetObjectRequest withResponseHeaders(ResponseHeaderOverrides responseHeaderOverrides0) {
    }

    public GetObjectRequest withS3ObjectId(S3ObjectId s3ObjectId0) {
    }

    public GetObjectRequest withSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public GetObjectRequest withUnmodifiedSinceConstraint(Date date0) {
    }

    public GetObjectRequest withVersionId(String s) {
    }
}

