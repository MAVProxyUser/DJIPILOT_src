package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;

public class VerifyRequest extends AmazonWebServiceRequest implements Serializable {
    private List grantTokens;
    private String keyId;
    private ByteBuffer message;
    private String messageType;
    private ByteBuffer signature;
    private String signingAlgorithm;

    @Override
    public boolean equals(Object object0) {
    }

    public List getGrantTokens() {
    }

    public String getKeyId() {
    }

    public ByteBuffer getMessage() {
    }

    public String getMessageType() {
    }

    public ByteBuffer getSignature() {
    }

    public String getSigningAlgorithm() {
        return this.signingAlgorithm;
    }

    @Override
    public int hashCode() {
    }

    public void setGrantTokens(Collection collection0) {
    }

    public void setKeyId(String s) {
    }

    public void setMessage(ByteBuffer byteBuffer0) {
    }

    public void setMessageType(MessageType messageType0) {
    }

    public void setMessageType(String s) {
    }

    public void setSignature(ByteBuffer byteBuffer0) {
    }

    public void setSigningAlgorithm(SigningAlgorithmSpec signingAlgorithmSpec0) {
    }

    public void setSigningAlgorithm(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getKeyId() != null) {
            stringBuilder0.append("KeyId: " + this.getKeyId() + ",");
        }
        if(this.getMessage() != null) {
            stringBuilder0.append("Message: " + this.getMessage() + ",");
        }
        if(this.getMessageType() != null) {
            stringBuilder0.append("MessageType: " + this.getMessageType() + ",");
        }
        if(this.getSignature() != null) {
            stringBuilder0.append("Signature: " + this.getSignature() + ",");
        }
        if(this.getSigningAlgorithm() != null) {
            stringBuilder0.append("SigningAlgorithm: " + this.getSigningAlgorithm() + ",");
        }
        if(this.getGrantTokens() != null) {
            stringBuilder0.append("GrantTokens: " + this.getGrantTokens());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public VerifyRequest withGrantTokens(Collection collection0) {
    }

    public VerifyRequest withGrantTokens(String[] arr_s) {
    }

    public VerifyRequest withKeyId(String s) {
    }

    public VerifyRequest withMessage(ByteBuffer byteBuffer0) {
    }

    public VerifyRequest withMessageType(MessageType messageType0) {
    }

    public VerifyRequest withMessageType(String s) {
        this.messageType = s;
        return this;
    }

    public VerifyRequest withSignature(ByteBuffer byteBuffer0) {
    }

    public VerifyRequest withSigningAlgorithm(SigningAlgorithmSpec signingAlgorithmSpec0) {
    }

    public VerifyRequest withSigningAlgorithm(String s) {
    }
}

