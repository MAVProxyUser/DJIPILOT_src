package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Map;

public class GetOpenIdTokenRequest extends AmazonWebServiceRequest implements Serializable {
    private String identityId;
    private Map logins;

    public GetOpenIdTokenRequest addLoginsEntry(String s, String s1) {
    }

    public GetOpenIdTokenRequest clearLoginsEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getIdentityId() {
    }

    public Map getLogins() {
    }

    @Override
    public int hashCode() {
    }

    public void setIdentityId(String s) {
        this.identityId = s;
    }

    public void setLogins(Map map0) {
        this.logins = map0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getIdentityId() != null) {
            stringBuilder0.append("IdentityId: " + this.getIdentityId() + ",");
        }
        if(this.getLogins() != null) {
            stringBuilder0.append("Logins: " + this.getLogins());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public GetOpenIdTokenRequest withIdentityId(String s) {
    }

    public GetOpenIdTokenRequest withLogins(Map map0) {
    }
}

