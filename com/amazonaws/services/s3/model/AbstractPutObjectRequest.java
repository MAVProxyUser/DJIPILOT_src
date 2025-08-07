package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;

public abstract class AbstractPutObjectRequest extends AmazonWebServiceRequest implements S3DataSource, SSEAwsKeyManagementParamsProvider, SSECustomerKeyProvider, Serializable {
    private AccessControlList accessControlList;
    private String bucketName;
    private CannedAccessControlList cannedAcl;
    private File file;
    private transient InputStream inputStream;
    private String key;
    private ObjectMetadata metadata;
    private String redirectLocation;
    private SSEAwsKeyManagementParams sseAwsKeyManagementParams;
    private SSECustomerKey sseCustomerKey;
    private String storageClass;
    private ObjectTagging tagging;

    public AbstractPutObjectRequest(String s, String s1, File file0) {
    }

    protected AbstractPutObjectRequest(String s, String s1, InputStream inputStream0, ObjectMetadata objectMetadata0) {
    }

    public AbstractPutObjectRequest(String s, String s1, String s2) {
        this.bucketName = s;
        this.key = s1;
        this.redirectLocation = s2;
    }

    @Override  // com.amazonaws.AmazonWebServiceRequest
    public AmazonWebServiceRequest clone() {
    }

    public AbstractPutObjectRequest clone() {
    }

    @Override  // com.amazonaws.AmazonWebServiceRequest
    public Object clone() throws CloneNotSupportedException {
    }

    protected final AbstractPutObjectRequest copyPutObjectBaseTo(AbstractPutObjectRequest abstractPutObjectRequest0) {
        this.copyBaseTo(abstractPutObjectRequest0);
        ObjectMetadata objectMetadata0 = this.getMetadata();
        AbstractPutObjectRequest abstractPutObjectRequest1 = abstractPutObjectRequest0.withAccessControlList(this.getAccessControlList()).withCannedAcl(this.getCannedAcl()).withInputStream(this.getInputStream());
        return objectMetadata0 == null ? abstractPutObjectRequest1.withMetadata(null).withRedirectLocation(this.getRedirectLocation()).withStorageClass(this.getStorageClass()).withSSEAwsKeyManagementParams(this.getSSEAwsKeyManagementParams()).withSSECustomerKey(this.getSSECustomerKey()) : abstractPutObjectRequest1.withMetadata(objectMetadata0.clone()).withRedirectLocation(this.getRedirectLocation()).withStorageClass(this.getStorageClass()).withSSEAwsKeyManagementParams(this.getSSEAwsKeyManagementParams()).withSSECustomerKey(this.getSSECustomerKey());
    }

    public AccessControlList getAccessControlList() {
        return this.accessControlList;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public CannedAccessControlList getCannedAcl() {
    }

    @Override  // com.amazonaws.services.s3.model.S3DataSource
    public File getFile() {
    }

    @Override  // com.amazonaws.services.s3.model.S3DataSource
    public InputStream getInputStream() {
    }

    public String getKey() {
    }

    public ObjectMetadata getMetadata() {
    }

    public ProgressListener getProgressListener() {
    }

    public String getRedirectLocation() {
    }

    @Override  // com.amazonaws.services.s3.model.SSEAwsKeyManagementParamsProvider
    public SSEAwsKeyManagementParams getSSEAwsKeyManagementParams() {
    }

    @Override  // com.amazonaws.services.s3.model.SSECustomerKeyProvider
    public SSECustomerKey getSSECustomerKey() {
    }

    public String getStorageClass() {
    }

    public ObjectTagging getTagging() {
    }

    public void setAccessControlList(AccessControlList accessControlList0) {
        this.accessControlList = accessControlList0;
    }

    public void setBucketName(String s) {
    }

    public void setCannedAcl(CannedAccessControlList cannedAccessControlList0) {
    }

    @Override  // com.amazonaws.services.s3.model.S3DataSource
    public void setFile(File file0) {
    }

    @Override  // com.amazonaws.services.s3.model.S3DataSource
    public void setInputStream(InputStream inputStream0) {
    }

    public void setKey(String s) {
    }

    public void setMetadata(ObjectMetadata objectMetadata0) {
    }

    @Deprecated
    public void setProgressListener(ProgressListener progressListener0) {
        this.setGeneralProgressListener(new LegacyS3ProgressListener(progressListener0));
    }

    public void setRedirectLocation(String s) {
        this.redirectLocation = s;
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

    public void setStorageClass(String s) {
    }

    public void setTagging(ObjectTagging objectTagging0) {
    }

    public AbstractPutObjectRequest withAccessControlList(AccessControlList accessControlList0) {
    }

    public AbstractPutObjectRequest withBucketName(String s) {
    }

    public AbstractPutObjectRequest withCannedAcl(CannedAccessControlList cannedAccessControlList0) {
    }

    public AbstractPutObjectRequest withFile(File file0) {
        this.setFile(file0);
        return this;
    }

    public AbstractPutObjectRequest withInputStream(InputStream inputStream0) {
    }

    public AbstractPutObjectRequest withKey(String s) {
    }

    public AbstractPutObjectRequest withMetadata(ObjectMetadata objectMetadata0) {
        this.setMetadata(objectMetadata0);
        return this;
    }

    @Deprecated
    public AbstractPutObjectRequest withProgressListener(ProgressListener progressListener0) {
        this.setProgressListener(progressListener0);
        return this;
    }

    public AbstractPutObjectRequest withRedirectLocation(String s) {
    }

    public AbstractPutObjectRequest withSSEAwsKeyManagementParams(SSEAwsKeyManagementParams sSEAwsKeyManagementParams0) {
    }

    public AbstractPutObjectRequest withSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public AbstractPutObjectRequest withStorageClass(StorageClass storageClass0) {
    }

    public AbstractPutObjectRequest withStorageClass(String s) {
    }

    public AbstractPutObjectRequest withTagging(ObjectTagging objectTagging0) {
    }
}

