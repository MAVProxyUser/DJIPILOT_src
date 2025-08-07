package com.alibaba.sdk.android.oss.common.auth;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

public class OSSFederationToken {
    private String bnb;
    private String bnc;
    private String bnd;
    private long bne;

    public OSSFederationToken(String s, String s1, String s2, long v) {
    }

    public OSSFederationToken(String s, String s1, String s2, String s3) {
    }

    public void Ooo(String s) {
        try {
            SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss");
            simpleDateFormat0.setTimeZone(TimeZone.getTimeZone("UTC"));
            this.bne = simpleDateFormat0.parse(s).getTime() / 1000L;
        }
        catch(ParseException parseException0) {
            this.bne = 0x65F9FF0BL;
        }
    }

    public void Oooo(String s) {
    }

    public void Ooooo(String s) {
        this.bnb = s;
    }

    public void Oooooo(String s) {
    }

    public long getExpiration() {
    }

    public void setExpiration(long v) {
        this.bne = v;
    }

    @Override
    public String toString() {
    }

    public String xD() {
    }

    public String xE() {
    }

    public String xF() {
    }
}

