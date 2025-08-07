package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.callback.OSSRetryCallback;
import java.util.Map;

public class PutObjectRequest extends OSSRequest {
    private String boC;
    private byte[] boD;
    private ObjectMetadata boM;
    private OSSProgressCallback boN;
    private Map boS;
    private Map boT;
    private String boy;
    private OSSRetryCallback bpQ;
    private String bucketName;

    public PutObjectRequest(String s, String s1, String s2) {
    }

    public PutObjectRequest(String s, String s1, String s2, ObjectMetadata objectMetadata0) {
        this.setBucketName(s);
        this.Uuuu(s1);
        this.Uuu(s2);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(objectMetadata0);
    }

    public PutObjectRequest(String s, String s1, byte[] arr_b) {
    }

    public PutObjectRequest(String s, String s1, byte[] arr_b, ObjectMetadata objectMetadata0) {
    }

    public void Uuu(String s) {
    }

    public void Uuuu(String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSProgressCallback oSSProgressCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRetryCallback oSSRetryCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectMetadata objectMetadata0) {
    }

    public String getBucketName() {
    }

    public void setBucketName(String s) {
    }

    public Map yA() {
    }

    public Map yB() {
    }

    public String yl() {
        return this.boy;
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

    public OSSRetryCallback zu() {
        return this.bpQ;
    }
}

