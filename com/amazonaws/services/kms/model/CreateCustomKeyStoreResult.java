package com.amazonaws.services.kms.model;

import java.io.Serializable;

public class CreateCustomKeyStoreResult implements Serializable {
    private String customKeyStoreId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getCustomKeyStoreId() {
    }

    @Override
    public int hashCode() {
        return this.getCustomKeyStoreId() == null ? 0x1F : 0x1F + this.getCustomKeyStoreId().hashCode();
    }

    public void setCustomKeyStoreId(String s) {
    }

    @Override
    public String toString() {
    }

    public CreateCustomKeyStoreResult withCustomKeyStoreId(String s) {
    }
}

