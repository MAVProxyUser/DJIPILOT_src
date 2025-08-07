package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class InitiateMultipartUploadRequest extends AmazonWebServiceRequest implements SSEAwsKeyManagementParamsProvider, SSECustomerKeyProvider, Serializable {
    private AccessControlList accessControlList;
    private String bucketName;
    private CannedAccessControlList cannedACL;
    private boolean isRequesterPays;
    private String key;
    public ObjectMetadata objectMetadata;
    private String redirectLocation;
    private SSEAwsKeyManagementParams sseAwsKeyManagementParams;
    private SSECustomerKey sseCustomerKey;
    private StorageClass storageClass;
    private ObjectTagging tagging;

    public InitiateMultipartUploadRequest(String s, String s1) {
    }

    public InitiateMultipartUploadRequest(String s, String s1, ObjectMetadata objectMetadata0) {
    }

    public AccessControlList getAccessControlList() {
        return this.accessControlList;
    }

    public String getBucketName() {
    }

    public CannedAccessControlList getCannedACL() {
    }

    public String getKey() {
    }

    public ObjectMetadata getObjectMetadata() {
    }

    public String getRedirectLocation() {
    }

    @Override  // com.amazonaws.services.s3.model.SSEAwsKeyManagementParamsProvider
    public SSEAwsKeyManagementParams getSSEAwsKeyManagementParams() {
    }

    @Override  // com.amazonaws.services.s3.model.SSECustomerKeyProvider
    public SSECustomerKey getSSECustomerKey() {
    }

    public StorageClass getStorageClass() {
    }

    public ObjectTagging getTagging() {
    }

    public boolean isRequesterPays() {
        return this.isRequesterPays;
    }

    public void setAccessControlList(AccessControlList accessControlList0) {
    }

    public void setBucketName(String s) {
        this.bucketName = s;
    }

    public void setCannedACL(CannedAccessControlList cannedAccessControlList0) {
        this.cannedACL = cannedAccessControlList0;
    }

    public void setKey(String s) {
    }

    public void setObjectMetadata(ObjectMetadata objectMetadata0) {
    }

    public void setRedirectLocation(String s) {
    }

    public void setRequesterPays(boolean z) {
    }

    public void setSSEAwsKeyManagementParams(SSEAwsKeyManagementParams sSEAwsKeyManagementParams0) {
        if(sSEAwsKeyManagementParams0 != null && this.sseCustomerKey != null) {
            throw new IllegalArgumentException("Either SSECustomerKey or SSEAwsKeyManagementParams must not be set at the same time.");
        }
        this.sseAwsKeyManagementParams = sSEAwsKeyManagementParams0;
    }

    public void setSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public void setStorageClass(StorageClass storageClass0) {
    }

    public void setTagging(ObjectTagging objectTagging0) {
    }

    public InitiateMultipartUploadRequest withAccessControlList(AccessControlList accessControlList0) {
        this.setAccessControlList(accessControlList0);
        return this;
    }

    public InitiateMultipartUploadRequest withBucketName(String s) {
    }

    public InitiateMultipartUploadRequest withCannedACL(CannedAccessControlList cannedAccessControlList0) {
    }

    public InitiateMultipartUploadRequest withKey(String s) {
        this.key = s;
        return this;
    }

    public InitiateMultipartUploadRequest withObjectMetadata(ObjectMetadata objectMetadata0) {
    }

    public InitiateMultipartUploadRequest withRedirectLocation(String s) {
    }

    public InitiateMultipartUploadRequest withRequesterPays(boolean z) {
        this.setRequesterPays(z);
        return this;
    }

    public InitiateMultipartUploadRequest withSSEAwsKeyManagementParams(SSEAwsKeyManagementParams sSEAwsKeyManagementParams0) {
        this.setSSEAwsKeyManagementParams(sSEAwsKeyManagementParams0);
        return this;
    }

    public InitiateMultipartUploadRequest withSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public InitiateMultipartUploadRequest withStorageClass(StorageClass storageClass0) {
        this.storageClass = storageClass0;
        return this;
    }

    public InitiateMultipartUploadRequest withStorageClass(String s) {
    }

    public InitiateMultipartUploadRequest withTagging(ObjectTagging objectTagging0) {
        this.setTagging(objectTagging0);
        return this;
    }
}

