package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetIdentityPoolRolesRequest extends AmazonWebServiceRequest implements Serializable {
    private String identityPoolId;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof GetIdentityPoolRolesRequest)) {
            return false;
        }
        return ((((GetIdentityPoolRolesRequest)object0).getIdentityPoolId() == null ? 1 : 0) ^ (this.getIdentityPoolId() == null ? 1 : 0)) != 0 ? false : ((GetIdentityPoolRolesRequest)object0).getIdentityPoolId() == null || (((GetIdentityPoolRolesRequest)object0).getIdentityPoolId().equals(this.getIdentityPoolId()));
    }

    public String getIdentityPoolId() {
    }

    @Override
    public int hashCode() {
    }

    public void setIdentityPoolId(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getIdentityPoolId() != null) {
            stringBuilder0.append("IdentityPoolId: " + this.getIdentityPoolId());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public GetIdentityPoolRolesRequest withIdentityPoolId(String s) {
    }
}

