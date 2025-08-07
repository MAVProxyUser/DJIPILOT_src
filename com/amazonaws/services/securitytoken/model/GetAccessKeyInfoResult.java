package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class GetAccessKeyInfoResult implements Serializable {
    private String account;

    @Override
    public boolean equals(Object object0) {
    }

    public String getAccount() {
    }

    @Override
    public int hashCode() {
        return this.getAccount() == null ? 0x1F : 0x1F + this.getAccount().hashCode();
    }

    public void setAccount(String s) {
    }

    @Override
    public String toString() {
    }

    public GetAccessKeyInfoResult withAccount(String s) {
        this.account = s;
        return this;
    }
}

