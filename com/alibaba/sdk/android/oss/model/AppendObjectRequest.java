package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;

public class AppendObjectRequest extends OSSRequest {
    private String boC;
    private byte[] boD;
    private ObjectMetadata boM;
    private OSSProgressCallback boN;
    private Long boO;
    private String boy;
    private String bucketName;
    private long position;

    public AppendObjectRequest(String s, String s1, String s2) {
    }

    public AppendObjectRequest(String s, String s1, String s2, ObjectMetadata objectMetadata0) {
    }

    public AppendObjectRequest(String s, String s1, byte[] arr_b) {
    }

    public AppendObjectRequest(String s, String s1, byte[] arr_b, ObjectMetadata objectMetadata0) {
    }

    public void Kkkkkkkkkkkkkkkkkkk(long v) {
    }

    public void Uuu(String s) {
    }

    public void Uuuu(String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(byte[] arr_b) {
        this.boD = arr_b;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSProgressCallback oSSProgressCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectMetadata objectMetadata0) {
        this.boM = objectMetadata0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public long getPosition() {
    }

    public void setBucketName(String s) {
        this.bucketName = s;
    }

    public String yl() {
    }

    public String ym() {
    }

    public byte[] yn() {
    }

    public ObjectMetadata yv() {
        return this.boM;
    }

    public OSSProgressCallback yw() {
    }

    public Long yx() {
    }
}

