package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;

public class MappingRule implements Serializable {
    private String claim;
    private String matchType;
    private String roleARN;
    private String value;

    @Override
    public boolean equals(Object object0) {
    }

    public String getClaim() {
    }

    public String getMatchType() {
    }

    public String getRoleARN() {
    }

    public String getValue() {
    }

    @Override
    public int hashCode() {
    }

    public void setClaim(String s) {
    }

    public void setMatchType(MappingRuleMatchType mappingRuleMatchType0) {
        this.matchType = mappingRuleMatchType0.toString();
    }

    public void setMatchType(String s) {
    }

    public void setRoleARN(String s) {
    }

    public void setValue(String s) {
    }

    @Override
    public String toString() {
    }

    public MappingRule withClaim(String s) {
    }

    public MappingRule withMatchType(MappingRuleMatchType mappingRuleMatchType0) {
    }

    public MappingRule withMatchType(String s) {
        this.matchType = s;
        return this;
    }

    public MappingRule withRoleARN(String s) {
    }

    public MappingRule withValue(String s) {
    }
}

