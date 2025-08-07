package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ListIdentitiesResult implements Serializable {
    private List identities;
    private String identityPoolId;
    private String nextToken;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof ListIdentitiesResult)) {
            return false;
        }
        if(((((ListIdentitiesResult)object0).getIdentityPoolId() == null ? 1 : 0) ^ (this.getIdentityPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ListIdentitiesResult)object0).getIdentityPoolId() != null && !((ListIdentitiesResult)object0).getIdentityPoolId().equals(this.getIdentityPoolId())) {
            return false;
        }
        if(((((ListIdentitiesResult)object0).getIdentities() == null ? 1 : 0) ^ (this.getIdentities() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ListIdentitiesResult)object0).getIdentities() != null && !((ListIdentitiesResult)object0).getIdentities().equals(this.getIdentities())) {
            return false;
        }
        return ((((ListIdentitiesResult)object0).getNextToken() == null ? 1 : 0) ^ (this.getNextToken() == null ? 1 : 0)) != 0 ? false : ((ListIdentitiesResult)object0).getNextToken() == null || (((ListIdentitiesResult)object0).getNextToken().equals(this.getNextToken()));
    }

    public List getIdentities() {
    }

    public String getIdentityPoolId() {
    }

    public String getNextToken() {
    }

    @Override
    public int hashCode() {
    }

    public void setIdentities(Collection collection0) {
        if(collection0 == null) {
            this.identities = null;
            return;
        }
        this.identities = new ArrayList(collection0);
    }

    public void setIdentityPoolId(String s) {
        this.identityPoolId = s;
    }

    public void setNextToken(String s) {
    }

    @Override
    public String toString() {
    }

    public ListIdentitiesResult withIdentities(Collection collection0) {
    }

    public ListIdentitiesResult withIdentities(IdentityDescription[] arr_identityDescription) {
    }

    public ListIdentitiesResult withIdentityPoolId(String s) {
        this.identityPoolId = s;
        return this;
    }

    public ListIdentitiesResult withNextToken(String s) {
    }
}

