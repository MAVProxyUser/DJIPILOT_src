package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CompleteMultipartUploadRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private boolean isRequesterPays;
    private String key;
    private List partETags;
    private String uploadId;

    public CompleteMultipartUploadRequest() {
    }

    public CompleteMultipartUploadRequest(String s, String s1, String s2, List list0) {
        this.partETags = new ArrayList();
        this.bucketName = s;
        this.key = s1;
        this.uploadId = s2;
        this.partETags = list0;
    }

    public String getBucketName() {
    }

    public String getKey() {
    }

    public List getPartETags() {
        return this.partETags;
    }

    public String getUploadId() {
    }

    public boolean isRequesterPays() {
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
    }

    public void setPartETags(List list0) {
    }

    public void setRequesterPays(boolean z) {
        this.isRequesterPays = z;
    }

    public void setUploadId(String s) {
    }

    public CompleteMultipartUploadRequest withBucketName(String s) {
    }

    public CompleteMultipartUploadRequest withKey(String s) {
        this.key = s;
        return this;
    }

    public CompleteMultipartUploadRequest withPartETags(Collection collection0) {
    }

    public CompleteMultipartUploadRequest withPartETags(List list0) {
    }

    public CompleteMultipartUploadRequest withPartETags(UploadPartResult[] arr_uploadPartResult) {
        for(int v = 0; v < arr_uploadPartResult.length; ++v) {
            UploadPartResult uploadPartResult0 = arr_uploadPartResult[v];
            this.partETags.add(new PartETag(uploadPartResult0.getPartNumber(), uploadPartResult0.getETag()));
        }
        return this;
    }

    public CompleteMultipartUploadRequest withRequesterPays(boolean z) {
    }

    public CompleteMultipartUploadRequest withUploadId(String s) {
    }
}

