package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class UnlinkIdentityRequest extends AmazonWebServiceRequest implements Serializable {
    private String identityId;
    private Map logins;
    private List loginsToRemove;

    public UnlinkIdentityRequest addLoginsEntry(String s, String s1) {
    }

    public UnlinkIdentityRequest clearLoginsEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getIdentityId() {
    }

    public Map getLogins() {
    }

    public List getLoginsToRemove() {
    }

    @Override
    public int hashCode() {
    }

    public void setIdentityId(String s) {
    }

    public void setLogins(Map map0) {
    }

    public void setLoginsToRemove(Collection collection0) {
    }

    @Override
    public String toString() {
    }

    public UnlinkIdentityRequest withIdentityId(String s) {
        this.identityId = s;
        return this;
    }

    public UnlinkIdentityRequest withLogins(Map map0) {
    }

    public UnlinkIdentityRequest withLoginsToRemove(Collection collection0) {
    }

    public UnlinkIdentityRequest withLoginsToRemove(String[] arr_s) {
    }
}

