package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Map;

public class GetCredentialsForIdentityRequest extends AmazonWebServiceRequest implements Serializable {
    private String customRoleArn;
    private String identityId;
    private Map logins;

    public GetCredentialsForIdentityRequest addLoginsEntry(String s, String s1) {
    }

    public GetCredentialsForIdentityRequest clearLoginsEntries() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof GetCredentialsForIdentityRequest)) {
            return false;
        }
        if(((((GetCredentialsForIdentityRequest)object0).getIdentityId() == null ? 1 : 0) ^ (this.getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GetCredentialsForIdentityRequest)object0).getIdentityId() != null && !((GetCredentialsForIdentityRequest)object0).getIdentityId().equals(this.getIdentityId())) {
            return false;
        }
        if(((((GetCredentialsForIdentityRequest)object0).getLogins() == null ? 1 : 0) ^ (this.getLogins() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GetCredentialsForIdentityRequest)object0).getLogins() != null && !((GetCredentialsForIdentityRequest)object0).getLogins().equals(this.getLogins())) {
            return false;
        }
        return ((((GetCredentialsForIdentityRequest)object0).getCustomRoleArn() == null ? 1 : 0) ^ (this.getCustomRoleArn() == null ? 1 : 0)) != 0 ? false : ((GetCredentialsForIdentityRequest)object0).getCustomRoleArn() == null || (((GetCredentialsForIdentityRequest)object0).getCustomRoleArn().equals(this.getCustomRoleArn()));
    }

    public String getCustomRoleArn() {
    }

    public String getIdentityId() {
    }

    public Map getLogins() {
    }

    @Override
    public int hashCode() {
    }

    public void setCustomRoleArn(String s) {
        this.customRoleArn = s;
    }

    public void setIdentityId(String s) {
        this.identityId = s;
    }

    public void setLogins(Map map0) {
    }

    @Override
    public String toString() {
    }

    public GetCredentialsForIdentityRequest withCustomRoleArn(String s) {
    }

    public GetCredentialsForIdentityRequest withIdentityId(String s) {
        this.identityId = s;
        return this;
    }

    public GetCredentialsForIdentityRequest withLogins(Map map0) {
    }
}

