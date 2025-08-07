package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetObjectMetadataRequest extends AmazonWebServiceRequest implements SSECustomerKeyProvider, Serializable {
    private String bucketName;
    private boolean isRequesterPays;
    private String key;
    private Integer partNumber;
    private SSECustomerKey sseCustomerKey;
    private String versionId;

    public GetObjectMetadataRequest(String s, String s1) {
    }

    public GetObjectMetadataRequest(String s, String s1, String s2) {
    }

    public String getBucketName() {
    }

    public String getKey() {
    }

    public Integer getPartNumber() {
    }

    @Override  // com.amazonaws.services.s3.model.SSECustomerKeyProvider
    public SSECustomerKey getSSECustomerKey() {
    }

    public String getVersionId() {
        return this.versionId;
    }

    public boolean isRequesterPays() {
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
        this.key = s;
    }

    public void setPartNumber(Integer integer0) {
    }

    public void setRequesterPays(boolean z) {
    }

    public void setSSECustomerKey(SSECustomerKey sSECustomerKey0) {
        this.sseCustomerKey = sSECustomerKey0;
    }

    public void setVersionId(String s) {
    }

    public GetObjectMetadataRequest withBucketName(String s) {
    }

    public GetObjectMetadataRequest withKey(String s) {
    }

    public GetObjectMetadataRequest withPartNumber(Integer integer0) {
        this.setPartNumber(integer0);
        return this;
    }

    public GetObjectMetadataRequest withRequesterPays(boolean z) {
    }

    public GetObjectMetadataRequest withSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public GetObjectMetadataRequest withVersionId(String s) {
    }
}

