package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class LookupDeveloperIdentityResult implements Serializable {
    private List developerUserIdentifierList;
    private String identityId;
    private String nextToken;

    @Override
    public boolean equals(Object object0) {
    }

    public List getDeveloperUserIdentifierList() {
    }

    public String getIdentityId() {
    }

    public String getNextToken() {
    }

    @Override
    public int hashCode() {
    }

    public void setDeveloperUserIdentifierList(Collection collection0) {
        if(collection0 == null) {
            this.developerUserIdentifierList = null;
            return;
        }
        this.developerUserIdentifierList = new ArrayList(collection0);
    }

    public void setIdentityId(String s) {
    }

    public void setNextToken(String s) {
    }

    @Override
    public String toString() {
    }

    public LookupDeveloperIdentityResult withDeveloperUserIdentifierList(Collection collection0) {
    }

    public LookupDeveloperIdentityResult withDeveloperUserIdentifierList(String[] arr_s) {
    }

    public LookupDeveloperIdentityResult withIdentityId(String s) {
        this.identityId = s;
        return this;
    }

    public LookupDeveloperIdentityResult withNextToken(String s) {
    }
}

