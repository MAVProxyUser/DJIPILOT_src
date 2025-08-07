package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class GetSessionTokenResult implements Serializable {
    private Credentials credentials;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof GetSessionTokenResult)) {
            return false;
        }
        return ((((GetSessionTokenResult)object0).getCredentials() == null ? 1 : 0) ^ (this.getCredentials() == null ? 1 : 0)) != 0 ? false : ((GetSessionTokenResult)object0).getCredentials() == null || (((GetSessionTokenResult)object0).getCredentials().equals(this.getCredentials()));
    }

    public Credentials getCredentials() {
        return this.credentials;
    }

    @Override
    public int hashCode() {
    }

    public void setCredentials(Credentials credentials0) {
        this.credentials = credentials0;
    }

    @Override
    public String toString() {
    }

    public GetSessionTokenResult withCredentials(Credentials credentials0) {
    }
}

