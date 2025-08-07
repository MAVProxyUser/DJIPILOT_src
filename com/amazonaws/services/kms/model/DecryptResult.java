package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;

public class DecryptResult implements Serializable {
    private String encryptionAlgorithm;
    private String keyId;
    private ByteBuffer plaintext;

    @Override
    public boolean equals(Object object0) {
    }

    public String getEncryptionAlgorithm() {
    }

    public String getKeyId() {
    }

    public ByteBuffer getPlaintext() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getKeyId() == null ? 0 : this.getKeyId().hashCode();
        int v2 = this.getPlaintext() == null ? 0 : this.getPlaintext().hashCode();
        if(this.getEncryptionAlgorithm() != null) {
            v = this.getEncryptionAlgorithm().hashCode();
        }
        return ((v1 + 0x1F) * 0x1F + v2) * 0x1F + v;
    }

    public void setEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
    }

    public void setEncryptionAlgorithm(String s) {
    }

    public void setKeyId(String s) {
    }

    public void setPlaintext(ByteBuffer byteBuffer0) {
        this.plaintext = byteBuffer0;
    }

    @Override
    public String toString() {
    }

    public DecryptResult withEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
    }

    public DecryptResult withEncryptionAlgorithm(String s) {
    }

    public DecryptResult withKeyId(String s) {
    }

    public DecryptResult withPlaintext(ByteBuffer byteBuffer0) {
    }
}

