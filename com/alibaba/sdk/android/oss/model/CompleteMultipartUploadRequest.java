package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CompleteMultipartUploadRequest extends OSSRequest {
    private ObjectMetadata boM;
    private Map boS;
    private Map boT;
    private String boy;
    private String bucketName;
    private List partETags;
    private String uploadId;

    public CompleteMultipartUploadRequest(String s, String s1, String s2, List list0) {
        this.partETags = new ArrayList();
        this.setBucketName(s);
        this.Uuuu(s1);
        this.setUploadId(s2);
        this.setPartETags(list0);
    }

    public void Uuuu(String s) {
        this.boy = s;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectMetadata objectMetadata0) {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public List getPartETags() {
    }

    public String getUploadId() {
    }

    public void setBucketName(String s) {
    }

    public void setPartETags(List list0) {
    }

    public void setUploadId(String s) {
        this.uploadId = s;
    }

    public Map yA() {
    }

    public Map yB() {
        return this.boT;
    }

    public String yl() {
    }

    public ObjectMetadata yv() {
    }
}

