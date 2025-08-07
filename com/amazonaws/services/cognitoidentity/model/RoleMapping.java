package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;

public class RoleMapping implements Serializable {
    private String ambiguousRoleResolution;
    private RulesConfigurationType rulesConfiguration;
    private String type;

    @Override
    public boolean equals(Object object0) {
    }

    public String getAmbiguousRoleResolution() {
    }

    public RulesConfigurationType getRulesConfiguration() {
        return this.rulesConfiguration;
    }

    public String getType() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getType() == null ? 0 : this.getType().hashCode();
        int v2 = this.getAmbiguousRoleResolution() == null ? 0 : this.getAmbiguousRoleResolution().hashCode();
        if(this.getRulesConfiguration() != null) {
            v = this.getRulesConfiguration().hashCode();
        }
        return ((v1 + 0x1F) * 0x1F + v2) * 0x1F + v;
    }

    public void setAmbiguousRoleResolution(AmbiguousRoleResolutionType ambiguousRoleResolutionType0) {
    }

    public void setAmbiguousRoleResolution(String s) {
    }

    public void setRulesConfiguration(RulesConfigurationType rulesConfigurationType0) {
    }

    public void setType(RoleMappingType roleMappingType0) {
    }

    public void setType(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getType() != null) {
            stringBuilder0.append("Type: " + this.getType() + ",");
        }
        if(this.getAmbiguousRoleResolution() != null) {
            stringBuilder0.append("AmbiguousRoleResolution: " + this.getAmbiguousRoleResolution() + ",");
        }
        if(this.getRulesConfiguration() != null) {
            stringBuilder0.append("RulesConfiguration: " + this.getRulesConfiguration());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public RoleMapping withAmbiguousRoleResolution(AmbiguousRoleResolutionType ambiguousRoleResolutionType0) {
    }

    public RoleMapping withAmbiguousRoleResolution(String s) {
    }

    public RoleMapping withRulesConfiguration(RulesConfigurationType rulesConfigurationType0) {
    }

    public RoleMapping withType(RoleMappingType roleMappingType0) {
    }

    public RoleMapping withType(String s) {
    }
}

