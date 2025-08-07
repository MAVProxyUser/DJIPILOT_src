package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.event.ProgressListener;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;

public class PutObjectRequest extends AbstractPutObjectRequest implements Serializable {
    private boolean isRequesterPays;

    public PutObjectRequest(String s, String s1, File file0) {
    }

    public PutObjectRequest(String s, String s1, InputStream inputStream0, ObjectMetadata objectMetadata0) {
    }

    public PutObjectRequest(String s, String s1, String s2) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AmazonWebServiceRequest clone() {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest clone() {
    }

    public PutObjectRequest clone() {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public Object clone() throws CloneNotSupportedException {
    }

    public boolean isRequesterPays() {
        return this.isRequesterPays;
    }

    public void setRequesterPays(boolean z) {
        this.isRequesterPays = z;
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withAccessControlList(AccessControlList accessControlList0) {
    }

    public PutObjectRequest withAccessControlList(AccessControlList accessControlList0) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withBucketName(String s) {
    }

    public PutObjectRequest withBucketName(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withCannedAcl(CannedAccessControlList cannedAccessControlList0) {
    }

    public PutObjectRequest withCannedAcl(CannedAccessControlList cannedAccessControlList0) {
        return (PutObjectRequest)super.withCannedAcl(cannedAccessControlList0);
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withFile(File file0) {
    }

    public PutObjectRequest withFile(File file0) {
    }

    @Override  // com.amazonaws.AmazonWebServiceRequest
    public AmazonWebServiceRequest withGeneralProgressListener(ProgressListener progressListener0) {
    }

    public PutObjectRequest withGeneralProgressListener(ProgressListener progressListener0) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withInputStream(InputStream inputStream0) {
    }

    public PutObjectRequest withInputStream(InputStream inputStream0) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withKey(String s) {
        return this.withKey(s);
    }

    public PutObjectRequest withKey(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withMetadata(ObjectMetadata objectMetadata0) {
        return this.withMetadata(objectMetadata0);
    }

    public PutObjectRequest withMetadata(ObjectMetadata objectMetadata0) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    @Deprecated
    public AbstractPutObjectRequest withProgressListener(com.amazonaws.services.s3.model.ProgressListener progressListener0) {
        return this.withProgressListener(progressListener0);
    }

    public PutObjectRequest withProgressListener(com.amazonaws.services.s3.model.ProgressListener progressListener0) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withRedirectLocation(String s) {
    }

    public PutObjectRequest withRedirectLocation(String s) {
    }

    public PutObjectRequest withRequesterPays(boolean z) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withSSEAwsKeyManagementParams(SSEAwsKeyManagementParams sSEAwsKeyManagementParams0) {
    }

    public PutObjectRequest withSSEAwsKeyManagementParams(SSEAwsKeyManagementParams sSEAwsKeyManagementParams0) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public PutObjectRequest withSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withStorageClass(StorageClass storageClass0) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withStorageClass(String s) {
        return this.withStorageClass(s);
    }

    public PutObjectRequest withStorageClass(StorageClass storageClass0) {
    }

    public PutObjectRequest withStorageClass(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest withTagging(ObjectTagging objectTagging0) {
    }

    public PutObjectRequest withTagging(ObjectTagging objectTagging0) {
        super.setTagging(objectTagging0);
        return this;
    }
}

