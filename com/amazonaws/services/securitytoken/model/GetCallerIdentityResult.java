package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class GetCallerIdentityResult implements Serializable {
    private String account;
    private String arn;
    private String userId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getAccount() {
    }

    public String getArn() {
    }

    public String getUserId() {
    }

    @Override
    public int hashCode() {
    }

    public void setAccount(String s) {
    }

    public void setArn(String s) {
    }

    public void setUserId(String s) {
    }

    @Override
    public String toString() {
    }

    public GetCallerIdentityResult withAccount(String s) {
    }

    public GetCallerIdentityResult withArn(String s) {
    }

    public GetCallerIdentityResult withUserId(String s) {
        this.userId = s;
        return this;
    }
}

