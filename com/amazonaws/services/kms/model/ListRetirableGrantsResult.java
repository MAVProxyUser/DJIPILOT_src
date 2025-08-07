package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class ListRetirableGrantsResult implements Serializable {
    private List grants;
    private String nextMarker;
    private Boolean truncated;

    @Override
    public boolean equals(Object object0) {
    }

    public List getGrants() {
    }

    public String getNextMarker() {
    }

    public Boolean getTruncated() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getGrants() == null ? 0 : this.getGrants().hashCode();
        int v2 = this.getNextMarker() == null ? 0 : this.getNextMarker().hashCode();
        if(this.getTruncated() != null) {
            v = this.getTruncated().hashCode();
        }
        return ((v1 + 0x1F) * 0x1F + v2) * 0x1F + v;
    }

    public Boolean isTruncated() {
        return this.truncated;
    }

    public void setGrants(Collection collection0) {
    }

    public void setNextMarker(String s) {
    }

    public void setTruncated(Boolean boolean0) {
        this.truncated = boolean0;
    }

    @Override
    public String toString() {
    }

    public ListRetirableGrantsResult withGrants(Collection collection0) {
    }

    public ListRetirableGrantsResult withGrants(GrantListEntry[] arr_grantListEntry) {
    }

    public ListRetirableGrantsResult withNextMarker(String s) {
    }

    public ListRetirableGrantsResult withTruncated(Boolean boolean0) {
    }
}

