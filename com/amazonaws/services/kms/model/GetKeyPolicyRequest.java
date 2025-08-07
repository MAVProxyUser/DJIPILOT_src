package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetKeyPolicyRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;
    private String policyName;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
    }

    public String getPolicyName() {
    }

    @Override
    public int hashCode() {
    }

    public void setKeyId(String s) {
    }

    public void setPolicyName(String s) {
    }

    @Override
    public String toString() {
    }

    public GetKeyPolicyRequest withKeyId(String s) {
    }

    public GetKeyPolicyRequest withPolicyName(String s) {
    }
}

