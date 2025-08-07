package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class FederatedUser implements Serializable {
    private String arn;
    private String federatedUserId;

    public FederatedUser() {
    }

    public FederatedUser(String s, String s1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getArn() {
        return this.arn;
    }

    public String getFederatedUserId() {
    }

    @Override
    public int hashCode() {
    }

    public void setArn(String s) {
    }

    public void setFederatedUserId(String s) {
    }

    @Override
    public String toString() {
    }

    public FederatedUser withArn(String s) {
    }

    public FederatedUser withFederatedUserId(String s) {
    }
}

