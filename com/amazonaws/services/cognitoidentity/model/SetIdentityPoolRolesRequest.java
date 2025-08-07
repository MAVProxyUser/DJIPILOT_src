package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class SetIdentityPoolRolesRequest extends AmazonWebServiceRequest implements Serializable {
    private String identityPoolId;
    private Map roleMappings;
    private Map roles;

    public SetIdentityPoolRolesRequest addRoleMappingsEntry(String s, RoleMapping roleMapping0) {
        if(this.roleMappings == null) {
            this.roleMappings = new HashMap();
        }
        if(!this.roleMappings.containsKey(s)) {
            this.roleMappings.put(s, roleMapping0);
            return this;
        }
        throw new IllegalArgumentException("Duplicated keys (" + s.toString() + ") are provided.");
    }

    public SetIdentityPoolRolesRequest addRolesEntry(String s, String s1) {
    }

    public SetIdentityPoolRolesRequest clearRoleMappingsEntries() {
    }

    public SetIdentityPoolRolesRequest clearRolesEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getIdentityPoolId() {
    }

    public Map getRoleMappings() {
    }

    public Map getRoles() {
    }

    @Override
    public int hashCode() {
    }

    public void setIdentityPoolId(String s) {
    }

    public void setRoleMappings(Map map0) {
    }

    public void setRoles(Map map0) {
    }

    @Override
    public String toString() {
    }

    public SetIdentityPoolRolesRequest withIdentityPoolId(String s) {
        this.identityPoolId = s;
        return this;
    }

    public SetIdentityPoolRolesRequest withRoleMappings(Map map0) {
    }

    public SetIdentityPoolRolesRequest withRoles(Map map0) {
        this.roles = map0;
        return this;
    }
}

