package com.amazonaws.services.s3.model;

import javax.crypto.SecretKey;

public class SSECustomerKey {
    private String algorithm;
    private final String base64EncodedKey;
    private String base64EncodedMd5;

    private SSECustomerKey() {
    }

    public SSECustomerKey(String s) {
        if(s != null && s.length() != 0) {
            this.algorithm = SSEAlgorithm.AES256.getAlgorithm();
            this.base64EncodedKey = s;
            return;
        }
        throw new IllegalArgumentException("Encryption key must be specified");
    }

    public SSECustomerKey(SecretKey secretKey0) {
    }

    public SSECustomerKey(byte[] arr_b) {
    }

    public static SSECustomerKey generateSSECustomerKeyForPresignUrl(String s) {
    }

    public String getAlgorithm() {
    }

    public String getKey() {
        return this.base64EncodedKey;
    }

    public String getMd5() {
        return this.base64EncodedMd5;
    }

    public void setAlgorithm(String s) {
    }

    public void setMd5(String s) {
    }

    public SSECustomerKey withAlgorithm(String s) {
    }

    public SSECustomerKey withMd5(String s) {
    }
}

