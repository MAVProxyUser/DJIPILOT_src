package com.alibaba.sdk.android.oss.model;

public class ImagePersistRequest extends OSSRequest {
    public String bpt;
    public String bpu;
    public String bpv;
    public String bpw;
    public String mAction;

    public ImagePersistRequest(String s, String s1, String s2, String s3, String s4) {
        this.bpt = s;
        this.bpu = s1;
        this.bpv = s2;
        this.bpw = s3;
        this.mAction = s4;
    }
}

