package com.amazonaws.services.kms.model;

import java.io.Serializable;

public class CreateKeyResult implements Serializable {
    private KeyMetadata keyMetadata;

    @Override
    public boolean equals(Object object0) {
    }

    public KeyMetadata getKeyMetadata() {
    }

    @Override
    public int hashCode() {
    }

    public void setKeyMetadata(KeyMetadata keyMetadata0) {
    }

    @Override
    public String toString() {
    }

    public CreateKeyResult withKeyMetadata(KeyMetadata keyMetadata0) {
        this.keyMetadata = keyMetadata0;
        return this;
    }
}

