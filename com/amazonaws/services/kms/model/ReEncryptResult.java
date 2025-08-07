package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;

public class ReEncryptResult implements Serializable {
    private ByteBuffer ciphertextBlob;
    private String destinationEncryptionAlgorithm;
    private String keyId;
    private String sourceEncryptionAlgorithm;
    private String sourceKeyId;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof ReEncryptResult)) {
            return false;
        }
        if(((((ReEncryptResult)object0).getCiphertextBlob() == null ? 1 : 0) ^ (this.getCiphertextBlob() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ReEncryptResult)object0).getCiphertextBlob() != null && !((ReEncryptResult)object0).getCiphertextBlob().equals(this.getCiphertextBlob())) {
            return false;
        }
        if(((((ReEncryptResult)object0).getSourceKeyId() == null ? 1 : 0) ^ (this.getSourceKeyId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ReEncryptResult)object0).getSourceKeyId() != null && !((ReEncryptResult)object0).getSourceKeyId().equals(this.getSourceKeyId())) {
            return false;
        }
        if(((((ReEncryptResult)object0).getKeyId() == null ? 1 : 0) ^ (this.getKeyId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ReEncryptResult)object0).getKeyId() != null && !((ReEncryptResult)object0).getKeyId().equals(this.getKeyId())) {
            return false;
        }
        if(((((ReEncryptResult)object0).getSourceEncryptionAlgorithm() == null ? 1 : 0) ^ (this.getSourceEncryptionAlgorithm() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ReEncryptResult)object0).getSourceEncryptionAlgorithm() != null && !((ReEncryptResult)object0).getSourceEncryptionAlgorithm().equals(this.getSourceEncryptionAlgorithm())) {
            return false;
        }
        return ((((ReEncryptResult)object0).getDestinationEncryptionAlgorithm() == null ? 1 : 0) ^ (this.getDestinationEncryptionAlgorithm() == null ? 1 : 0)) != 0 ? false : ((ReEncryptResult)object0).getDestinationEncryptionAlgorithm() == null || (((ReEncryptResult)object0).getDestinationEncryptionAlgorithm().equals(this.getDestinationEncryptionAlgorithm()));
    }

    public ByteBuffer getCiphertextBlob() {
        return this.ciphertextBlob;
    }

    public String getDestinationEncryptionAlgorithm() {
        return this.destinationEncryptionAlgorithm;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public String getSourceEncryptionAlgorithm() {
    }

    public String getSourceKeyId() {
    }

    @Override
    public int hashCode() {
    }

    public void setCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public void setDestinationEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
    }

    public void setDestinationEncryptionAlgorithm(String s) {
    }

    public void setKeyId(String s) {
    }

    public void setSourceEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
        this.sourceEncryptionAlgorithm = encryptionAlgorithmSpec0.toString();
    }

    public void setSourceEncryptionAlgorithm(String s) {
        this.sourceEncryptionAlgorithm = s;
    }

    public void setSourceKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public ReEncryptResult withCiphertextBlob(ByteBuffer byteBuffer0) {
        this.ciphertextBlob = byteBuffer0;
        return this;
    }

    public ReEncryptResult withDestinationEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
    }

    public ReEncryptResult withDestinationEncryptionAlgorithm(String s) {
    }

    public ReEncryptResult withKeyId(String s) {
    }

    public ReEncryptResult withSourceEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
    }

    public ReEncryptResult withSourceEncryptionAlgorithm(String s) {
    }

    public ReEncryptResult withSourceKeyId(String s) {
        this.sourceKeyId = s;
        return this;
    }
}

