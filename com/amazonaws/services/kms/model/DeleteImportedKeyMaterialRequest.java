package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DeleteImportedKeyMaterialRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
        return this.keyId;
    }

    @Override
    public int hashCode() {
        return this.getKeyId() == null ? 0x1F : 0x1F + this.getKeyId().hashCode();
    }

    public void setKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public DeleteImportedKeyMaterialRequest withKeyId(String s) {
    }
}

