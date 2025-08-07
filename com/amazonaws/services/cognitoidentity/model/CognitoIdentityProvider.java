package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;

public class CognitoIdentityProvider implements Serializable {
    private String clientId;
    private String providerName;
    private Boolean serverSideTokenCheck;

    @Override
    public boolean equals(Object object0) {
    }

    public String getClientId() {
    }

    public String getProviderName() {
    }

    public Boolean getServerSideTokenCheck() {
    }

    @Override
    public int hashCode() {
    }

    public Boolean isServerSideTokenCheck() {
    }

    public void setClientId(String s) {
    }

    public void setProviderName(String s) {
    }

    public void setServerSideTokenCheck(Boolean boolean0) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getProviderName() != null) {
            stringBuilder0.append("ProviderName: " + this.getProviderName() + ",");
        }
        if(this.getClientId() != null) {
            stringBuilder0.append("ClientId: " + this.getClientId() + ",");
        }
        if(this.getServerSideTokenCheck() != null) {
            stringBuilder0.append("ServerSideTokenCheck: " + this.getServerSideTokenCheck());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public CognitoIdentityProvider withClientId(String s) {
    }

    public CognitoIdentityProvider withProviderName(String s) {
        this.providerName = s;
        return this;
    }

    public CognitoIdentityProvider withServerSideTokenCheck(Boolean boolean0) {
        this.serverSideTokenCheck = boolean0;
        return this;
    }
}

