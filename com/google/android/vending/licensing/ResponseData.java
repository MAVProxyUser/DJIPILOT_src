package com.google.android.vending.licensing;

public class ResponseData {
    public String extra;
    public int nonce;
    public String packageName;
    public int responseCode;
    public long timestamp;
    public String userId;
    public String versionCode;

    public static ResponseData parse(String s) {
    }

    @Override
    public String toString() {
    }
}

