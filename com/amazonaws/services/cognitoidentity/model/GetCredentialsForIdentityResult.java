package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;

public class GetCredentialsForIdentityResult implements Serializable {
    private Credentials credentials;
    private String identityId;

    @Override
    public boolean equals(Object object0) {
    }

    public Credentials getCredentials() {
    }

    public String getIdentityId() {
        return this.identityId;
    }

    @Override
    public int hashCode() {
    }

    public void setCredentials(Credentials credentials0) {
    }

    public void setIdentityId(String s) {
        this.identityId = s;
    }

    @Override
    public String toString() {
    }

    public GetCredentialsForIdentityResult withCredentials(Credentials credentials0) {
    }

    public GetCredentialsForIdentityResult withIdentityId(String s) {
        this.identityId = s;
        return this;
    }
}

