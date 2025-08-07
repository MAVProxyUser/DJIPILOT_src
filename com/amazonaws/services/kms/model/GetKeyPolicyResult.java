package com.amazonaws.services.kms.model;

import java.io.Serializable;

public class GetKeyPolicyResult implements Serializable {
    private String policy;

    @Override
    public boolean equals(Object object0) {
    }

    public String getPolicy() {
    }

    @Override
    public int hashCode() {
    }

    public void setPolicy(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getPolicy() != null) {
            stringBuilder0.append("Policy: " + this.getPolicy());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public GetKeyPolicyResult withPolicy(String s) {
    }
}

