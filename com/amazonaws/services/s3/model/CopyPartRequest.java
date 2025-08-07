package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class CopyPartRequest extends AmazonWebServiceRequest implements S3AccelerateUnsupported, Serializable {
    private String destinationBucketName;
    private String destinationKey;
    private SSECustomerKey destinationSSECustomerKey;
    private Long firstByte;
    private Long lastByte;
    private final List matchingETagConstraints;
    private Date modifiedSinceConstraint;
    private final List nonmatchingEtagConstraints;
    private int partNumber;
    private String sourceBucketName;
    private String sourceKey;
    private SSECustomerKey sourceSSECustomerKey;
    private String sourceVersionId;
    private Date unmodifiedSinceConstraint;
    private String uploadId;

    public String getDestinationBucketName() {
    }

    public String getDestinationKey() {
    }

    public SSECustomerKey getDestinationSSECustomerKey() {
    }

    public Long getFirstByte() {
    }

    public Long getLastByte() {
    }

    public List getMatchingETagConstraints() {
    }

    public Date getModifiedSinceConstraint() {
    }

    public List getNonmatchingETagConstraints() {
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    public String getSourceBucketName() {
    }

    public String getSourceKey() {
    }

    public SSECustomerKey getSourceSSECustomerKey() {
    }

    public String getSourceVersionId() {
    }

    public Date getUnmodifiedSinceConstraint() {
    }

    public String getUploadId() {
    }

    public void setDestinationBucketName(String s) {
    }

    public void setDestinationKey(String s) {
    }

    public void setDestinationSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public void setFirstByte(Long long0) {
    }

    public void setLastByte(Long long0) {
    }

    public void setMatchingETagConstraints(List list0) {
        this.matchingETagConstraints.clear();
        this.matchingETagConstraints.addAll(list0);
    }

    public void setModifiedSinceConstraint(Date date0) {
        this.modifiedSinceConstraint = date0;
    }

    public void setNonmatchingETagConstraints(List list0) {
        this.nonmatchingEtagConstraints.clear();
        this.nonmatchingEtagConstraints.addAll(list0);
    }

    public void setPartNumber(int v) {
    }

    public void setSourceBucketName(String s) {
        this.sourceBucketName = s;
    }

    public void setSourceKey(String s) {
    }

    public void setSourceSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public void setSourceVersionId(String s) {
    }

    public void setUnmodifiedSinceConstraint(Date date0) {
    }

    public void setUploadId(String s) {
    }

    public CopyPartRequest withDestinationBucketName(String s) {
    }

    public CopyPartRequest withDestinationKey(String s) {
    }

    public CopyPartRequest withDestinationSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public CopyPartRequest withFirstByte(Long long0) {
        this.firstByte = long0;
        return this;
    }

    public CopyPartRequest withLastByte(Long long0) {
    }

    public CopyPartRequest withMatchingETagConstraint(String s) {
        this.matchingETagConstraints.add(s);
        return this;
    }

    public CopyPartRequest withMatchingETagConstraints(List list0) {
    }

    public CopyPartRequest withModifiedSinceConstraint(Date date0) {
    }

    public CopyPartRequest withNonmatchingETagConstraint(String s) {
        this.nonmatchingEtagConstraints.add(s);
        return this;
    }

    public CopyPartRequest withNonmatchingETagConstraints(List list0) {
    }

    public CopyPartRequest withPartNumber(int v) {
    }

    public CopyPartRequest withSourceBucketName(String s) {
        this.sourceBucketName = s;
        return this;
    }

    public CopyPartRequest withSourceKey(String s) {
    }

    public CopyPartRequest withSourceSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public CopyPartRequest withSourceVersionId(String s) {
    }

    public CopyPartRequest withUnmodifiedSinceConstraint(Date date0) {
    }

    public CopyPartRequest withUploadId(String s) {
    }
}

