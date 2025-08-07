package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;

public class GetOpenIdTokenResult implements Serializable {
    private String identityId;
    private String token;

    @Override
    public boolean equals(Object object0) {
    }

    public String getIdentityId() {
    }

    public String getToken() {
        return this.token;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getIdentityId() == null ? 0 : this.getIdentityId().hashCode();
        if(this.getToken() != null) {
            v = this.getToken().hashCode();
        }
        return (v1 + 0x1F) * 0x1F + v;
    }

    public void setIdentityId(String s) {
        this.identityId = s;
    }

    public void setToken(String s) {
    }

    @Override
    public String toString() {
    }

    public GetOpenIdTokenResult withIdentityId(String s) {
    }

    public GetOpenIdTokenResult withToken(String s) {
        this.token = s;
        return this;
    }
}

