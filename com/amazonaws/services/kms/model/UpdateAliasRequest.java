package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class UpdateAliasRequest extends AmazonWebServiceRequest implements Serializable {
    private String aliasName;
    private String targetKeyId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getAliasName() {
        return this.aliasName;
    }

    public String getTargetKeyId() {
        return this.targetKeyId;
    }

    @Override
    public int hashCode() {
    }

    public void setAliasName(String s) {
    }

    public void setTargetKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public UpdateAliasRequest withAliasName(String s) {
    }

    public UpdateAliasRequest withTargetKeyId(String s) {
    }
}

