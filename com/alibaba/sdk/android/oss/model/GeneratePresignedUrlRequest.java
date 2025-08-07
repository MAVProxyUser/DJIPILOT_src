package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.common.HttpMethod;
import java.util.HashMap;
import java.util.Map;

public class GeneratePresignedUrlRequest {
    private long bne;
    private HttpMethod boz;
    private String bpg;
    private Map bph;
    private String bucketName;
    private String contentType;
    private String key;
    private String process;

    public GeneratePresignedUrlRequest(String s, String s1) {
    }

    public GeneratePresignedUrlRequest(String s, String s1, long v) {
        this(s, s1, 3600L, HttpMethod.GET);
    }

    public GeneratePresignedUrlRequest(String s, String s1, long v, HttpMethod httpMethod0) {
        this.bph = new HashMap();
        this.bucketName = s;
        this.key = s1;
        this.bne = v;
        this.boz = httpMethod0;
    }

    public void Kkkkkkkkkkkkkkkkkkkkkk(String s, String s1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) {
        if(map0 != null) {
            if(this.bph != null && this.bph.size() > 0) {
                this.bph.clear();
            }
            this.bph.putAll(map0);
            return;
        }
        throw new NullPointerException("The argument \'queryParameter\' is null.");
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpMethod httpMethod0) {
    }

    public void Xxxxxx(String s) {
    }

    public String getBucketName() {
    }

    public String getContentMD5() {
    }

    public String getContentType() {
    }

    public long getExpiration() {
    }

    public String getKey() {
    }

    public void setBucketName(String s) {
    }

    public void setContentMD5(String s) {
    }

    public void setContentType(String s) {
    }

    public void setExpiration(long v) {
    }

    public void setKey(String s) {
        this.key = s;
    }

    public Map yN() {
    }

    public String yO() {
    }

    public HttpMethod yi() {
    }
}

