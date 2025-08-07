package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;

public class SignResult implements Serializable {
    private String keyId;
    private ByteBuffer signature;
    private String signingAlgorithm;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
    }

    public ByteBuffer getSignature() {
    }

    public String getSigningAlgorithm() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getKeyId() == null ? 0 : this.getKeyId().hashCode();
        int v2 = this.getSignature() == null ? 0 : this.getSignature().hashCode();
        if(this.getSigningAlgorithm() != null) {
            v = this.getSigningAlgorithm().hashCode();
        }
        return ((v1 + 0x1F) * 0x1F + v2) * 0x1F + v;
    }

    public void setKeyId(String s) {
        this.keyId = s;
    }

    public void setSignature(ByteBuffer byteBuffer0) {
        this.signature = byteBuffer0;
    }

    public void setSigningAlgorithm(SigningAlgorithmSpec signingAlgorithmSpec0) {
    }

    public void setSigningAlgorithm(String s) {
    }

    @Override
    public String toString() {
    }

    public SignResult withKeyId(String s) {
    }

    public SignResult withSignature(ByteBuffer byteBuffer0) {
    }

    public SignResult withSigningAlgorithm(SigningAlgorithmSpec signingAlgorithmSpec0) {
    }

    public SignResult withSigningAlgorithm(String s) {
    }
}

