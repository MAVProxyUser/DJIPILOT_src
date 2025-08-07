package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;

public class GenerateDataKeyPairWithoutPlaintextResult implements Serializable {
    private String keyId;
    private String keyPairSpec;
    private ByteBuffer privateKeyCiphertextBlob;
    private ByteBuffer publicKey;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
    }

    public String getKeyPairSpec() {
        return this.keyPairSpec;
    }

    public ByteBuffer getPrivateKeyCiphertextBlob() {
        return this.privateKeyCiphertextBlob;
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

    public void setPublicKey(ByteBuffer byteBuffer0) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getPrivateKeyCiphertextBlob() != null) {
            stringBuilder0.append("PrivateKeyCiphertextBlob: " + this.getPrivateKeyCiphertextBlob() + ",");
        }
        if(this.getPublicKey() != null) {
            stringBuilder0.append("PublicKey: " + this.getPublicKey() + ",");
        }
        if(this.getKeyId() != null) {
            stringBuilder0.append("KeyId: " + this.getKeyId() + ",");
        }
        if(this.getKeyPairSpec() != null) {
            stringBuilder0.append("KeyPairSpec: " + this.getKeyPairSpec());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public GenerateDataKeyPairWithoutPlaintextResult withKeyId(String s) {
    }

    public GenerateDataKeyPairWithoutPlaintextResult withKeyPairSpec(DataKeyPairSpec dataKeyPairSpec0) {
    }

    public GenerateDataKeyPairWithoutPlaintextResult withKeyPairSpec(String s) {
    }

    public GenerateDataKeyPairWithoutPlaintextResult withPrivateKeyCiphertextBlob(ByteBuffer byteBuffer0) {
        this.privateKeyCiphertextBlob = byteBuffer0;
        return this;
    }

    public GenerateDataKeyPairWithoutPlaintextResult withPublicKey(ByteBuffer byteBuffer0) {
    }
}

