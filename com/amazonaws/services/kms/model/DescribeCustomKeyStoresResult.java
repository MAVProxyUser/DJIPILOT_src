package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class DescribeCustomKeyStoresResult implements Serializable {
    private List customKeyStores;
    private String nextMarker;
    private Boolean truncated;

    @Override
    public boolean equals(Object object0) {
    }

    public List getCustomKeyStores() {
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

    public void setCustomKeyStores(Collection collection0) {
    }

    public void setNextMarker(String s) {
    }

    public void setTruncated(Boolean boolean0) {
        this.truncated = boolean0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getCustomKeyStores() != null) {
            stringBuilder0.append("CustomKeyStores: " + this.getCustomKeyStores() + ",");
        }
        if(this.getNextMarker() != null) {
            stringBuilder0.append("NextMarker: " + this.getNextMarker() + ",");
        }
        if(this.getTruncated() != null) {
            stringBuilder0.append("Truncated: " + this.getTruncated());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public DescribeCustomKeyStoresResult withCustomKeyStores(Collection collection0) {
    }

    public DescribeCustomKeyStoresResult withCustomKeyStores(CustomKeyStoresListEntry[] arr_customKeyStoresListEntry) {
    }

    public DescribeCustomKeyStoresResult withNextMarker(String s) {
    }

    public DescribeCustomKeyStoresResult withTruncated(Boolean boolean0) {
    }
}

