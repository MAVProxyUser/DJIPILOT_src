package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DeleteAliasRequest extends AmazonWebServiceRequest implements Serializable {
    private String aliasName;

    @Override
    public boolean equals(Object object0) {
    }

    public String getAliasName() {
    }

    @Override
    public int hashCode() {
    }

    public void setAliasName(String s) {
    }

    @Override
    public String toString() {
    }

    public DeleteAliasRequest withAliasName(String s) {
        this.aliasName = s;
        return this;
    }
}

