package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;

public class GetOpenIdTokenForDeveloperIdentityResult implements Serializable {
    private String identityId;
    private String token;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof GetOpenIdTokenForDeveloperIdentityResult)) {
            return false;
        }
        if(((((GetOpenIdTokenForDeveloperIdentityResult)object0).getIdentityId() == null ? 1 : 0) ^ (this.getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GetOpenIdTokenForDeveloperIdentityResult)object0).getIdentityId() != null && !((GetOpenIdTokenForDeveloperIdentityResult)object0).getIdentityId().equals(this.getIdentityId())) {
            return false;
        }
        return ((((GetOpenIdTokenForDeveloperIdentityResult)object0).getToken() == null ? 1 : 0) ^ (this.getToken() == null ? 1 : 0)) != 0 ? false : ((GetOpenIdTokenForDeveloperIdentityResult)object0).getToken() == null || (((GetOpenIdTokenForDeveloperIdentityResult)object0).getToken().equals(this.getToken()));
    }

    public String getIdentityId() {
    }

    public String getToken() {
    }

    @Override
    public int hashCode() {
    }

    public void setIdentityId(String s) {
    }

    public void setToken(String s) {
    }

    @Override
    public String toString() {
    }

    public GetOpenIdTokenForDeveloperIdentityResult withIdentityId(String s) {
    }

    public GetOpenIdTokenForDeveloperIdentityResult withToken(String s) {
    }
}

