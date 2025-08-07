package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class AssumeRoleWithWebIdentityResult implements Serializable {
    private AssumedRoleUser assumedRoleUser;
    private String audience;
    private Credentials credentials;
    private Integer packedPolicySize;
    private String provider;
    private String subjectFromWebIdentityToken;

    @Override
    public boolean equals(Object object0) {
    }

    public AssumedRoleUser getAssumedRoleUser() {
    }

    public String getAudience() {
        return this.audience;
    }

    public Credentials getCredentials() {
    }

    public Integer getPackedPolicySize() {
    }

    public String getProvider() {
    }

    public String getSubjectFromWebIdentityToken() {
    }

    @Override
    public int hashCode() {
    }

    public void setAssumedRoleUser(AssumedRoleUser assumedRoleUser0) {
    }

    public void setAudience(String s) {
    }

    public void setCredentials(Credentials credentials0) {
    }

    public void setPackedPolicySize(Integer integer0) {
    }

    public void setProvider(String s) {
    }

    public void setSubjectFromWebIdentityToken(String s) {
    }

    @Override
    public String toString() {
    }

    public AssumeRoleWithWebIdentityResult withAssumedRoleUser(AssumedRoleUser assumedRoleUser0) {
        this.assumedRoleUser = assumedRoleUser0;
        return this;
    }

    public AssumeRoleWithWebIdentityResult withAudience(String s) {
        this.audience = s;
        return this;
    }

    public AssumeRoleWithWebIdentityResult withCredentials(Credentials credentials0) {
        this.credentials = credentials0;
        return this;
    }

    public AssumeRoleWithWebIdentityResult withPackedPolicySize(Integer integer0) {
    }

    public AssumeRoleWithWebIdentityResult withProvider(String s) {
    }

    public AssumeRoleWithWebIdentityResult withSubjectFromWebIdentityToken(String s) {
    }
}

