package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import java.util.Map;

public class MultipartUploadRequest extends OSSRequest {
    protected String boC;
    protected ObjectMetadata boM;
    protected OSSProgressCallback boN;
    protected Map boS;
    protected Map boT;
    protected String boy;
    protected String bucketName;
    protected long partSize;
    protected String uploadId;

    public MultipartUploadRequest(String s, String s1, String s2) {
    }

    public MultipartUploadRequest(String s, String s1, String s2, ObjectMetadata objectMetadata0) {
    }

    public void Uuu(String s) {
    }

    public void Uuuu(String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSProgressCallback oSSProgressCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectMetadata objectMetadata0) {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public long getPartSize() {
        return this.partSize;
    }

    public String getUploadId() {
    }

    public void setBucketName(String s) {
    }

    public void setPartSize(long v) {
    }

    public void setUploadId(String s) {
    }

    public Map yA() {
    }

    public Map yB() {
    }

    public String yl() {
    }

    public String ym() {
        return this.boC;
    }

    public ObjectMetadata yv() {
    }

    public OSSProgressCallback yw() {
        return this.boN;
    }
}

