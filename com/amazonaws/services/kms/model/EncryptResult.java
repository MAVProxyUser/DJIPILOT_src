package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;

public class EncryptResult implements Serializable {
    private ByteBuffer ciphertextBlob;
    private String encryptionAlgorithm;
    private String keyId;

    @Override
    public boolean equals(Object object0) {
    }

    public ByteBuffer getCiphertextBlob() {
    }

    public String getEncryptionAlgorithm() {
    }

    public String getKeyId() {
    }

    @Override
    public int hashCode() {
    }

    public void setCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public void setEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
        this.encryptionAlgorithm = encryptionAlgorithmSpec0.toString();
    }

    public void setEncryptionAlgorithm(String s) {
    }

    public void setKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public EncryptResult withCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public EncryptResult withEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
        this.encryptionAlgorithm = encryptionAlgorithmSpec0.toString();
        return this;
    }

    public EncryptResult withEncryptionAlgorithm(String s) {
        this.encryptionAlgorithm = s;
        return this;
    }

    public EncryptResult withKeyId(String s) {
    }
}

