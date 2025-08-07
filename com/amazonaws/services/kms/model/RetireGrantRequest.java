package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class RetireGrantRequest extends AmazonWebServiceRequest implements Serializable {
    private String grantId;
    private String grantToken;
    private String keyId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getGrantId() {
        return this.grantId;
    }

    public String getGrantToken() {
    }

    public String getKeyId() {
    }

    @Override
    public int hashCode() {
    }

    public void setGrantId(String s) {
        this.grantId = s;
    }

    public void setGrantToken(String s) {
    }

    public void setKeyId(String s) {
        this.keyId = s;
    }

    @Override
    public String toString() {
    }

    public RetireGrantRequest withGrantId(String s) {
    }

    public RetireGrantRequest withGrantToken(String s) {
    }

    public RetireGrantRequest withKeyId(String s) {
    }
}

