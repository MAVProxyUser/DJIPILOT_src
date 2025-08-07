package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DisableKeyRotationRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof DisableKeyRotationRequest)) {
            return false;
        }
        return ((((DisableKeyRotationRequest)object0).getKeyId() == null ? 1 : 0) ^ (this.getKeyId() == null ? 1 : 0)) != 0 ? false : ((DisableKeyRotationRequest)object0).getKeyId() == null || (((DisableKeyRotationRequest)object0).getKeyId().equals(this.getKeyId()));
    }

    public String getKeyId() {
        return this.keyId;
    }

    @Override
    public int hashCode() {
    }

    public void setKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public DisableKeyRotationRequest withKeyId(String s) {
    }
}

