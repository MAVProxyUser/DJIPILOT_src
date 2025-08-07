package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class GetFederationTokenResult implements Serializable {
    private Credentials credentials;
    private FederatedUser federatedUser;
    private Integer packedPolicySize;

    @Override
    public boolean equals(Object object0) {
    }

    public Credentials getCredentials() {
        return this.credentials;
    }

    public FederatedUser getFederatedUser() {
    }

    public Integer getPackedPolicySize() {
    }

    @Override
    public int hashCode() {
    }

    public void setCredentials(Credentials credentials0) {
    }

    public void setFederatedUser(FederatedUser federatedUser0) {
    }

    public void setPackedPolicySize(Integer integer0) {
    }

    @Override
    public String toString() {
    }

    public GetFederationTokenResult withCredentials(Credentials credentials0) {
    }

    public GetFederationTokenResult withFederatedUser(FederatedUser federatedUser0) {
        this.federatedUser = federatedUser0;
        return this;
    }

    public GetFederationTokenResult withPackedPolicySize(Integer integer0) {
    }
}

