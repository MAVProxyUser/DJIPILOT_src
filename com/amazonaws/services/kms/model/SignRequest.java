package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class SignRequest extends AmazonWebServiceRequest implements Serializable {
    private List grantTokens;
    private String keyId;
    private ByteBuffer message;
    private String messageType;
    private String signingAlgorithm;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof SignRequest)) {
            return false;
        }
        if(((((SignRequest)object0).getKeyId() == null ? 1 : 0) ^ (this.getKeyId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((SignRequest)object0).getKeyId() != null && !((SignRequest)object0).getKeyId().equals(this.getKeyId())) {
            return false;
        }
        if(((((SignRequest)object0).getMessage() == null ? 1 : 0) ^ (this.getMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((SignRequest)object0).getMessage() != null && !((SignRequest)object0).getMessage().equals(this.getMessage())) {
            return false;
        }
        if(((((SignRequest)object0).getMessageType() == null ? 1 : 0) ^ (this.getMessageType() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((SignRequest)object0).getMessageType() != null && !((SignRequest)object0).getMessageType().equals(this.getMessageType())) {
            return false;
        }
        if(((((SignRequest)object0).getGrantTokens() == null ? 1 : 0) ^ (this.getGrantTokens() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((SignRequest)object0).getGrantTokens() != null && !((SignRequest)object0).getGrantTokens().equals(this.getGrantTokens())) {
            return false;
        }
        return ((((SignRequest)object0).getSigningAlgorithm() == null ? 1 : 0) ^ (this.getSigningAlgorithm() == null ? 1 : 0)) != 0 ? false : ((SignRequest)object0).getSigningAlgorithm() == null || (((SignRequest)object0).getSigningAlgorithm().equals(this.getSigningAlgorithm()));
    }

    public List getGrantTokens() {
        return this.grantTokens;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public ByteBuffer getMessage() {
    }

    public String getMessageType() {
    }

    public String getSigningAlgorithm() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getKeyId() == null ? 0 : this.getKeyId().hashCode();
        int v2 = this.getMessage() == null ? 0 : this.getMessage().hashCode();
        int v3 = this.getMessageType() == null ? 0 : this.getMessageType().hashCode();
        int v4 = this.getGrantTokens() == null ? 0 : this.getGrantTokens().hashCode();
        if(this.getSigningAlgorithm() != null) {
            v = this.getSigningAlgorithm().hashCode();
        }
        return ((((v1 + 0x1F) * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
    }

    public void setGrantTokens(Collection collection0) {
        if(collection0 == null) {
            this.grantTokens = null;
            return;
        }
        this.grantTokens = new ArrayList(collection0);
    }

    public void setKeyId(String s) {
    }

    public void setMessage(ByteBuffer byteBuffer0) {
        this.message = byteBuffer0;
    }

    public void setMessageType(MessageType messageType0) {
    }

    public void setMessageType(String s) {
    }

    public void setSigningAlgorithm(SigningAlgorithmSpec signingAlgorithmSpec0) {
    }

    public void setSigningAlgorithm(String s) {
    }

    @Override
    public String toString() {
    }

    public SignRequest withGrantTokens(Collection collection0) {
    }

    public SignRequest withGrantTokens(String[] arr_s) {
    }

    public SignRequest withKeyId(String s) {
    }

    public SignRequest withMessage(ByteBuffer byteBuffer0) {
        this.message = byteBuffer0;
        return this;
    }

    public SignRequest withMessageType(MessageType messageType0) {
    }

    public SignRequest withMessageType(String s) {
        this.messageType = s;
        return this;
    }

    public SignRequest withSigningAlgorithm(SigningAlgorithmSpec signingAlgorithmSpec0) {
    }

    public SignRequest withSigningAlgorithm(String s) {
    }
}

