package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class ListKeysResult implements Serializable {
    private List keys;
    private String nextMarker;
    private Boolean truncated;

    @Override
    public boolean equals(Object object0) {
    }

    public List getKeys() {
    }

    public String getNextMarker() {
    }

    public Boolean getTruncated() {
    }

    @Override
    public int hashCode() {
    }

    public Boolean isTruncated() {
        return this.truncated;
    }

    public void setKeys(Collection collection0) {
    }

    public void setNextMarker(String s) {
    }

    public void setTruncated(Boolean boolean0) {
    }

    @Override
    public String toString() {
    }

    public ListKeysResult withKeys(Collection collection0) {
    }

    public ListKeysResult withKeys(KeyListEntry[] arr_keyListEntry) {
    }

    public ListKeysResult withNextMarker(String s) {
    }

    public ListKeysResult withTruncated(Boolean boolean0) {
    }
}

