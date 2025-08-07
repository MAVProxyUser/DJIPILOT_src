package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Map;

public class GetIdRequest extends AmazonWebServiceRequest implements Serializable {
    private String accountId;
    private String identityPoolId;
    private Map logins;

    public GetIdRequest addLoginsEntry(String s, String s1) {
    }

    public GetIdRequest clearLoginsEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getAccountId() {
    }

    public String getIdentityPoolId() {
    }

    public Map getLogins() {
    }

    @Override
    public int hashCode() {
    }

    public void setAccountId(String s) {
    }

    public void setIdentityPoolId(String s) {
    }

    public void setLogins(Map map0) {
    }

    @Override
    public String toString() {
    }

    public GetIdRequest withAccountId(String s) {
    }

    public GetIdRequest withIdentityPoolId(String s) {
        this.identityPoolId = s;
        return this;
    }

    public GetIdRequest withLogins(Map map0) {
    }
}

