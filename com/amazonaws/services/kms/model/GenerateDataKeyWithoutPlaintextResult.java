package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;

public class GenerateDataKeyWithoutPlaintextResult implements Serializable {
    private ByteBuffer ciphertextBlob;
    private String keyId;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof GenerateDataKeyWithoutPlaintextResult)) {
            return false;
        }
        if(((((GenerateDataKeyWithoutPlaintextResult)object0).getCiphertextBlob() == null ? 1 : 0) ^ (this.getCiphertextBlob() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GenerateDataKeyWithoutPlaintextResult)object0).getCiphertextBlob() != null && !((GenerateDataKeyWithoutPlaintextResult)object0).getCiphertextBlob().equals(this.getCiphertextBlob())) {
            return false;
        }
        return ((((GenerateDataKeyWithoutPlaintextResult)object0).getKeyId() == null ? 1 : 0) ^ (this.getKeyId() == null ? 1 : 0)) != 0 ? false : ((GenerateDataKeyWithoutPlaintextResult)object0).getKeyId() == null || (((GenerateDataKeyWithoutPlaintextResult)object0).getKeyId().equals(this.getKeyId()));
    }

    public ByteBuffer getCiphertextBlob() {
        return this.ciphertextBlob;
    }

    public String getKeyId() {
        return this.keyId;
    }

    @Override
    public int hashCode() {
    }

    public void setCiphertextBlob(ByteBuffer byteBuffer0) {
        this.ciphertextBlob = byteBuffer0;
    }

    public void setKeyId(String s) {
        this.keyId = s;
    }

    @Override
    public String toString() {
    }

    public GenerateDataKeyWithoutPlaintextResult withCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public GenerateDataKeyWithoutPlaintextResult withKeyId(String s) {
    }
}

