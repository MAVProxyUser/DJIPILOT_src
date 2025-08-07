package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.Map;

public class GrantConstraints implements Serializable {
    private Map encryptionContextEquals;
    private Map encryptionContextSubset;

    public GrantConstraints addEncryptionContextEqualsEntry(String s, String s1) {
    }

    public GrantConstraints addEncryptionContextSubsetEntry(String s, String s1) {
    }

    public GrantConstraints clearEncryptionContextEqualsEntries() {
    }

    public GrantConstraints clearEncryptionContextSubsetEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Map getEncryptionContextEquals() {
    }

    public Map getEncryptionContextSubset() {
    }

    @Override
    public int hashCode() {
    }

    public void setEncryptionContextEquals(Map map0) {
    }

    public void setEncryptionContextSubset(Map map0) {
    }

    @Override
    public String toString() {
    }

    public GrantConstraints withEncryptionContextEquals(Map map0) {
    }

    public GrantConstraints withEncryptionContextSubset(Map map0) {
    }
}

