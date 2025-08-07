package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class UpdateKeyDescriptionRequest extends AmazonWebServiceRequest implements Serializable {
    private String description;
    private String keyId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getDescription() {
    }

    public String getKeyId() {
    }

    @Override
    public int hashCode() {
    }

    public void setDescription(String s) {
    }

    public void setKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public UpdateKeyDescriptionRequest withDescription(String s) {
        this.description = s;
        return this;
    }

    public UpdateKeyDescriptionRequest withKeyId(String s) {
    }
}

