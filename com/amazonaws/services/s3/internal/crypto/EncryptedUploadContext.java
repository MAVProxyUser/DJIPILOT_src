package com.amazonaws.services.s3.internal.crypto;

import javax.crypto.SecretKey;

public class EncryptedUploadContext extends MultipartUploadContext {
    private final SecretKey envelopeEncryptionKey;
    private byte[] firstIV;
    private byte[] nextIV;

    public EncryptedUploadContext(String s, String s1, SecretKey secretKey0) {
        super(s, s1);
        this.envelopeEncryptionKey = secretKey0;
    }

    public SecretKey getEnvelopeEncryptionKey() {
    }

    public byte[] getFirstInitializationVector() {
    }

    public byte[] getNextInitializationVector() {
        return this.nextIV;
    }

    public void setFirstInitializationVector(byte[] arr_b) {
    }

    public void setNextInitializationVector(byte[] arr_b) {
    }
}

