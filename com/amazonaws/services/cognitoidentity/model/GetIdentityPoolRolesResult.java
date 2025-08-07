package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.Map;

public class GetIdentityPoolRolesResult implements Serializable {
    private String identityPoolId;
    private Map roleMappings;
    private Map roles;

    public GetIdentityPoolRolesResult addRoleMappingsEntry(String s, RoleMapping roleMapping0) {
    }

    public GetIdentityPoolRolesResult addRolesEntry(String s, String s1) {
    }

    public GetIdentityPoolRolesResult clearRoleMappingsEntries() {
    }

    public GetIdentityPoolRolesResult clearRolesEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getIdentityPoolId() {
    }

    public Map getRoleMappings() {
    }

    public Map getRoles() {
        return this.roles;
    }

    @Override
    public int hashCode() {
    }

    public void setIdentityPoolId(String s) {
        this.identityPoolId = s;
    }

    public void setRoleMappings(Map map0) {
    }

    public void setRoles(Map map0) {
    }

    @Override
    public String toString() {
    }

    public GetIdentityPoolRolesResult withIdentityPoolId(String s) {
    }

    public GetIdentityPoolRolesResult withRoleMappings(Map map0) {
    }

    public GetIdentityPoolRolesResult withRoles(Map map0) {
    }
}

