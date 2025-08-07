package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;

public class IdentityPoolShortDescription implements Serializable {
    private String identityPoolId;
    private String identityPoolName;

    @Override
    public boolean equals(Object object0) {
    }

    public String getIdentityPoolId() {
    }

    public String getIdentityPoolName() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getIdentityPoolId() == null ? 0 : this.getIdentityPoolId().hashCode();
        if(this.getIdentityPoolName() != null) {
            v = this.getIdentityPoolName().hashCode();
        }
        return (v1 + 0x1F) * 0x1F + v;
    }

    public void setIdentityPoolId(String s) {
        this.identityPoolId = s;
    }

    public void setIdentityPoolName(String s) {
    }

    @Override
    public String toString() {
    }

    public IdentityPoolShortDescription withIdentityPoolId(String s) {
    }

    public IdentityPoolShortDescription withIdentityPoolName(String s) {
    }
}

