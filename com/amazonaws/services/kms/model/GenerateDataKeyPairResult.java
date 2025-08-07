package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;

public class GenerateDataKeyPairResult implements Serializable {
    private String keyId;
    private String keyPairSpec;
    private ByteBuffer privateKeyCiphertextBlob;
    private ByteBuffer privateKeyPlaintext;
    private ByteBuffer publicKey;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
        return this.keyId;
    }

    public String getKeyPairSpec() {
    }

    public ByteBuffer getPrivateKeyCiphertextBlob() {
    }

    public ByteBuffer getPrivateKeyPlaintext() {
        return this.privateKeyPlaintext;
    }

    public ByteBuffer getPublicKey() {
    }

    @Override
    public int hashCode() {
    }

    public void setKeyId(String s) {
    }

    public void setKeyPairSpec(DataKeyPairSpec dataKeyPairSpec0) {
    }

    public void setKeyPairSpec(String s) {
    }

    public void setPrivateKeyCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public void setPrivateKeyPlaintext(ByteBuffer byteBuffer0) {
    }

    public void setPublicKey(ByteBuffer byteBuffer0) {
    }

    @Override
    public String toString() {
    }

    public GenerateDataKeyPairResult withKeyId(String s) {
    }

    public GenerateDataKeyPairResult withKeyPairSpec(DataKeyPairSpec dataKeyPairSpec0) {
    }

    public GenerateDataKeyPairResult withKeyPairSpec(String s) {
    }

    public GenerateDataKeyPairResult withPrivateKeyCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public GenerateDataKeyPairResult withPrivateKeyPlaintext(ByteBuffer byteBuffer0) {
        this.privateKeyPlaintext = byteBuffer0;
        return this;
    }

    public GenerateDataKeyPairResult withPublicKey(ByteBuffer byteBuffer0) {
    }
}

