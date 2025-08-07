package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;

public class GenerateDataKeyResult implements Serializable {
    private ByteBuffer ciphertextBlob;
    private String keyId;
    private ByteBuffer plaintext;

    @Override
    public boolean equals(Object object0) {
    }

    public ByteBuffer getCiphertextBlob() {
        return this.ciphertextBlob;
    }

    public String getKeyId() {
    }

    public ByteBuffer getPlaintext() {
    }

    @Override
    public int hashCode() {
    }

    public void setCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public void setKeyId(String s) {
    }

    public void setPlaintext(ByteBuffer byteBuffer0) {
    }

    @Override
    public String toString() {
    }

    public GenerateDataKeyResult withCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public GenerateDataKeyResult withKeyId(String s) {
        this.keyId = s;
        return this;
    }

    public GenerateDataKeyResult withPlaintext(ByteBuffer byteBuffer0) {
    }
}

