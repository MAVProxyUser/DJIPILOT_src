package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class RevokeGrantRequest extends AmazonWebServiceRequest implements Serializable {
    private String grantId;
    private String keyId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getGrantId() {
    }

    public String getKeyId() {
    }

    @Override
    public int hashCode() {
    }

    public void setGrantId(String s) {
    }

    public void setKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public RevokeGrantRequest withGrantId(String s) {
    }

    public RevokeGrantRequest withKeyId(String s) {
    }
}

