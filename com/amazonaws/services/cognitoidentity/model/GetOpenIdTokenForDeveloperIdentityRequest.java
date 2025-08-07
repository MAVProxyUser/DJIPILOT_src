package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Map;

public class GetOpenIdTokenForDeveloperIdentityRequest extends AmazonWebServiceRequest implements Serializable {
    private String identityId;
    private String identityPoolId;
    private Map logins;
    private Long tokenDuration;

    public GetOpenIdTokenForDeveloperIdentityRequest addLoginsEntry(String s, String s1) {
    }

    public GetOpenIdTokenForDeveloperIdentityRequest clearLoginsEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getIdentityId() {
        return this.identityId;
    }

    public String getIdentityPoolId() {
    }

    public Map getLogins() {
    }

    public Long getTokenDuration() {
    }

    @Override
    public int hashCode() {
    }

    public void setIdentityId(String s) {
    }

    public void setIdentityPoolId(String s) {
        this.identityPoolId = s;
    }

    public void setLogins(Map map0) {
    }

    public void setTokenDuration(Long long0) {
    }

    @Override
    public String toString() {
    }

    public GetOpenIdTokenForDeveloperIdentityRequest withIdentityId(String s) {
    }

    public GetOpenIdTokenForDeveloperIdentityRequest withIdentityPoolId(String s) {
    }

    public GetOpenIdTokenForDeveloperIdentityRequest withLogins(Map map0) {
    }

    public GetOpenIdTokenForDeveloperIdentityRequest withTokenDuration(Long long0) {
    }
}

