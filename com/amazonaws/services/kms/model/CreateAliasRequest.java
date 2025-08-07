package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class CreateAliasRequest extends AmazonWebServiceRequest implements Serializable {
    private String aliasName;
    private String targetKeyId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getAliasName() {
    }

    public String getTargetKeyId() {
        return this.targetKeyId;
    }

    @Override
    public int hashCode() {
    }

    public void setAliasName(String s) {
        this.aliasName = s;
    }

    public void setTargetKeyId(String s) {
        this.targetKeyId = s;
    }

    @Override
    public String toString() {
    }

    public CreateAliasRequest withAliasName(String s) {
        this.aliasName = s;
        return this;
    }

    public CreateAliasRequest withTargetKeyId(String s) {
    }
}

