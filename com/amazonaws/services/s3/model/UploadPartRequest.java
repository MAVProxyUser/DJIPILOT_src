package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;

public class UploadPartRequest extends AmazonWebServiceRequest implements S3DataSource, SSECustomerKeyProvider, Serializable {
    private String bucketName;
    private File file;
    private long fileOffset;
    private int id;
    private transient InputStream inputStream;
    private boolean isLastPart;
    private boolean isRequesterPays;
    private String key;
    private int mainUploadId;
    private String md5Digest;
    private ObjectMetadata objectMetadata;
    private int partNumber;
    private long partSize;
    private static final long serialVersionUID;
    private SSECustomerKey sseCustomerKey;
    private String uploadId;

    public String getBucketName() {
    }

    @Override  // com.amazonaws.services.s3.model.S3DataSource
    public File getFile() {
    }

    public long getFileOffset() {
    }

    public int getId() {
    }

    @Override  // com.amazonaws.services.s3.model.S3DataSource
    public InputStream getInputStream() {
    }

    public String getKey() {
    }

    public int getMainUploadId() {
        return this.mainUploadId;
    }

    public String getMd5Digest() {
    }

    public ObjectMetadata getObjectMetadata() {
    }

    public int getPartNumber() {
    }

    public long getPartSize() {
        return this.partSize;
    }

    public ProgressListener getProgressListener() {
    }

    @Override  // com.amazonaws.services.s3.model.SSECustomerKeyProvider
    public SSECustomerKey getSSECustomerKey() {
    }

    public String getUploadId() {
    }

    public boolean isLastPart() {
    }

    public boolean isRequesterPays() {
        return this.isRequesterPays;
    }

    public void setBucketName(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.S3DataSource
    public void setFile(File file0) {
    }

    public void setFileOffset(long v) {
    }

    public void setId(int v) {
        this.id = v;
    }

    @Override  // com.amazonaws.services.s3.model.S3DataSource
    public void setInputStream(InputStream inputStream0) {
    }

    public void setKey(String s) {
    }

    public void setLastPart(boolean z) {
    }

    public void setMainUploadId(int v) {
    }

    public void setMd5Digest(String s) {
    }

    public void setObjectMetadata(ObjectMetadata objectMetadata0) {
    }

    public void setPartNumber(int v) {
        this.partNumber = v;
    }

    public void setPartSize(long v) {
    }

    public void setProgressListener(ProgressListener progressListener0) {
    }

    public void setRequesterPays(boolean z) {
    }

    public void setSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public void setUploadId(String s) {
    }

    public UploadPartRequest withBucketName(String s) {
        this.bucketName = s;
        return this;
    }

    public UploadPartRequest withFile(File file0) {
    }

    public UploadPartRequest withFileOffset(long v) {
    }

    public UploadPartRequest withId(int v) {
    }

    public UploadPartRequest withInputStream(InputStream inputStream0) {
    }

    public UploadPartRequest withKey(String s) {
    }

    public UploadPartRequest withLastPart(boolean z) {
    }

    public UploadPartRequest withMD5Digest(String s) {
        this.md5Digest = s;
        return this;
    }

    public UploadPartRequest withMainUploadId(int v) {
        this.mainUploadId = v;
        return this;
    }

    public UploadPartRequest withObjectMetadata(ObjectMetadata objectMetadata0) {
        this.setObjectMetadata(objectMetadata0);
        return this;
    }

    public UploadPartRequest withPartNumber(int v) {
    }

    public UploadPartRequest withPartSize(long v) {
    }

    public UploadPartRequest withProgressListener(ProgressListener progressListener0) {
    }

    public UploadPartRequest withRequesterPays(boolean z) {
        this.setRequesterPays(z);
        return this;
    }

    public UploadPartRequest withSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public UploadPartRequest withUploadId(String s) {
    }
}

