package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class CancelKeyDeletionRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
    }

    @Override
    public int hashCode() {
    }

    public void setKeyId(String s) {
        this.keyId = s;
    }

    @Override
    public String toString() {
    }

    public CancelKeyDeletionRequest withKeyId(String s) {
    }
}

