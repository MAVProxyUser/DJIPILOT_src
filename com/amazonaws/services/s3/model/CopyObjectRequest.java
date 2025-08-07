package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class CopyObjectRequest extends AmazonWebServiceRequest implements S3AccelerateUnsupported, SSEAwsKeyManagementParamsProvider, Serializable {
    private AccessControlList accessControlList;
    private CannedAccessControlList cannedACL;
    private String destinationBucketName;
    private String destinationKey;
    private SSECustomerKey destinationSSECustomerKey;
    private boolean isRequesterPays;
    private List matchingETagConstraints;
    private Date modifiedSinceConstraint;
    private ObjectMetadata newObjectMetadata;
    private ObjectTagging newObjectTagging;
    private List nonmatchingEtagConstraints;
    private String redirectLocation;
    private String sourceBucketName;
    private String sourceKey;
    private SSECustomerKey sourceSSECustomerKey;
    private String sourceVersionId;
    private SSEAwsKeyManagementParams sseAwsKeyManagementParams;
    private String storageClass;
    private Date unmodifiedSinceConstraint;

    public CopyObjectRequest(String s, String s1, String s2, String s3) {
    }

    public CopyObjectRequest(String s, String s1, String s2, String s3, String s4) {
    }

    public AccessControlList getAccessControlList() {
    }

    public CannedAccessControlList getCannedAccessControlList() {
    }

    public String getDestinationBucketName() {
    }

    public String getDestinationKey() {
    }

    public SSECustomerKey getDestinationSSECustomerKey() {
    }

    public List getMatchingETagConstraints() {
    }

    public Date getModifiedSinceConstraint() {
        return this.modifiedSinceConstraint;
    }

    public ObjectMetadata getNewObjectMetadata() {
        return this.newObjectMetadata;
    }

    public ObjectTagging getNewObjectTagging() {
    }

    public List getNonmatchingETagConstraints() {
        return this.nonmatchingEtagConstraints;
    }

    public String getRedirectLocation() {
    }

    @Override  // com.amazonaws.services.s3.model.SSEAwsKeyManagementParamsProvider
    public SSEAwsKeyManagementParams getSSEAwsKeyManagementParams() {
    }

    public String getSourceBucketName() {
    }

    public String getSourceKey() {
        return this.sourceKey;
    }

    public SSECustomerKey getSourceSSECustomerKey() {
    }

    public String getSourceVersionId() {
    }

    public String getStorageClass() {
    }

    public Date getUnmodifiedSinceConstraint() {
    }

    public boolean isRequesterPays() {
    }

    public void setAccessControlList(AccessControlList accessControlList0) {
    }

    public void setCannedAccessControlList(CannedAccessControlList cannedAccessControlList0) {
    }

    public void setDestinationBucketName(String s) {
    }

    public void setDestinationKey(String s) {
        this.destinationKey = s;
    }

    public void setDestinationSSECustomerKey(SSECustomerKey sSECustomerKey0) {
        this.destinationSSECustomerKey = sSECustomerKey0;
    }

    public void setMatchingETagConstraints(List list0) {
    }

    public void setModifiedSinceConstraint(Date date0) {
    }

    public void setNewObjectMetadata(ObjectMetadata objectMetadata0) {
    }

    public void setNewObjectTagging(ObjectTagging objectTagging0) {
    }

    public void setNonmatchingETagConstraints(List list0) {
    }

    public void setRedirectLocation(String s) {
    }

    public void setRequesterPays(boolean z) {
    }

    public void setSSEAwsKeyManagementParams(SSEAwsKeyManagementParams sSEAwsKeyManagementParams0) {
    }

    public void setSourceBucketName(String s) {
    }

    public void setSourceKey(String s) {
    }

    public void setSourceSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public void setSourceVersionId(String s) {
    }

    public void setStorageClass(StorageClass storageClass0) {
    }

    public void setStorageClass(String s) {
    }

    public void setUnmodifiedSinceConstraint(Date date0) {
    }

    public CopyObjectRequest withAccessControlList(AccessControlList accessControlList0) {
        this.setAccessControlList(accessControlList0);
        return this;
    }

    public CopyObjectRequest withCannedAccessControlList(CannedAccessControlList cannedAccessControlList0) {
    }

    public CopyObjectRequest withDestinationBucketName(String s) {
        this.setDestinationBucketName(s);
        return this;
    }

    public CopyObjectRequest withDestinationKey(String s) {
    }

    public CopyObjectRequest withDestinationSSECustomerKey(SSECustomerKey sSECustomerKey0) {
        this.setDestinationSSECustomerKey(sSECustomerKey0);
        return this;
    }

    public CopyObjectRequest withMatchingETagConstraint(String s) {
    }

    public CopyObjectRequest withModifiedSinceConstraint(Date date0) {
        this.setModifiedSinceConstraint(date0);
        return this;
    }

    public CopyObjectRequest withNewObjectMetadata(ObjectMetadata objectMetadata0) {
        this.setNewObjectMetadata(objectMetadata0);
        return this;
    }

    public CopyObjectRequest withNewObjectTagging(ObjectTagging objectTagging0) {
    }

    public CopyObjectRequest withNonmatchingETagConstraint(String s) {
    }

    public CopyObjectRequest withRedirectLocation(String s) {
    }

    public CopyObjectRequest withRequesterPays(boolean z) {
    }

    public CopyObjectRequest withSSEAwsKeyManagementParams(SSEAwsKeyManagementParams sSEAwsKeyManagementParams0) {
    }

    public CopyObjectRequest withSourceBucketName(String s) {
    }

    public CopyObjectRequest withSourceKey(String s) {
    }

    public CopyObjectRequest withSourceSSECustomerKey(SSECustomerKey sSECustomerKey0) {
        this.setSourceSSECustomerKey(sSECustomerKey0);
        return this;
    }

    public CopyObjectRequest withSourceVersionId(String s) {
        this.setSourceVersionId(s);
        return this;
    }

    public CopyObjectRequest withStorageClass(StorageClass storageClass0) {
    }

    public CopyObjectRequest withStorageClass(String s) {
    }

    public CopyObjectRequest withUnmodifiedSinceConstraint(Date date0) {
    }
}

