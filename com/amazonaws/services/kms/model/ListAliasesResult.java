package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ListAliasesResult implements Serializable {
    private List aliases;
    private String nextMarker;
    private Boolean truncated;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof ListAliasesResult)) {
            return false;
        }
        if(((((ListAliasesResult)object0).getAliases() == null ? 1 : 0) ^ (this.getAliases() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ListAliasesResult)object0).getAliases() != null && !((ListAliasesResult)object0).getAliases().equals(this.getAliases())) {
            return false;
        }
        if(((((ListAliasesResult)object0).getNextMarker() == null ? 1 : 0) ^ (this.getNextMarker() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ListAliasesResult)object0).getNextMarker() != null && !((ListAliasesResult)object0).getNextMarker().equals(this.getNextMarker())) {
            return false;
        }
        return ((((ListAliasesResult)object0).getTruncated() == null ? 1 : 0) ^ (this.getTruncated() == null ? 1 : 0)) != 0 ? false : ((ListAliasesResult)object0).getTruncated() == null || (((ListAliasesResult)object0).getTruncated().equals(this.getTruncated()));
    }

    public List getAliases() {
    }

    public String getNextMarker() {
    }

    public Boolean getTruncated() {
    }

    @Override
    public int hashCode() {
    }

    public Boolean isTruncated() {
    }

    public void setAliases(Collection collection0) {
        if(collection0 == null) {
            this.aliases = null;
            return;
        }
        this.aliases = new ArrayList(collection0);
    }

    public void setNextMarker(String s) {
    }

    public void setTruncated(Boolean boolean0) {
    }

    @Override
    public String toString() {
    }

    public ListAliasesResult withAliases(Collection collection0) {
    }

    public ListAliasesResult withAliases(AliasListEntry[] arr_aliasListEntry) {
    }

    public ListAliasesResult withNextMarker(String s) {
    }

    public ListAliasesResult withTruncated(Boolean boolean0) {
    }
}

