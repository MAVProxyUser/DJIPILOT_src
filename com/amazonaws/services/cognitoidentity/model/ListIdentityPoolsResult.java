package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class ListIdentityPoolsResult implements Serializable {
    private List identityPools;
    private String nextToken;

    @Override
    public boolean equals(Object object0) {
    }

    public List getIdentityPools() {
    }

    public String getNextToken() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getIdentityPools() == null ? 0 : this.getIdentityPools().hashCode();
        if(this.getNextToken() != null) {
            v = this.getNextToken().hashCode();
        }
        return (v1 + 0x1F) * 0x1F + v;
    }

    public void setIdentityPools(Collection collection0) {
    }

    public void setNextToken(String s) {
    }

    @Override
    public String toString() {
    }

    public ListIdentityPoolsResult withIdentityPools(Collection collection0) {
        this.setIdentityPools(collection0);
        return this;
    }

    public ListIdentityPoolsResult withIdentityPools(IdentityPoolShortDescription[] arr_identityPoolShortDescription) {
    }

    public ListIdentityPoolsResult withNextToken(String s) {
    }
}

