package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class AssumeRoleWithSAMLResult implements Serializable {
    private AssumedRoleUser assumedRoleUser;
    private String audience;
    private Credentials credentials;
    private String issuer;
    private String nameQualifier;
    private Integer packedPolicySize;
    private String subject;
    private String subjectType;

    @Override
    public boolean equals(Object object0) {
    }

    public AssumedRoleUser getAssumedRoleUser() {
    }

    public String getAudience() {
    }

    public Credentials getCredentials() {
    }

    public String getIssuer() {
    }

    public String getNameQualifier() {
        return this.nameQualifier;
    }

    public Integer getPackedPolicySize() {
    }

    public String getSubject() {
    }

    public String getSubjectType() {
    }

    @Override
    public int hashCode() {
    }

    public void setAssumedRoleUser(AssumedRoleUser assumedRoleUser0) {
    }

    public void setAudience(String s) {
        this.audience = s;
    }

    public void setCredentials(Credentials credentials0) {
    }

    public void setIssuer(String s) {
    }

    public void setNameQualifier(String s) {
    }

    public void setPackedPolicySize(Integer integer0) {
        this.packedPolicySize = integer0;
    }

    public void setSubject(String s) {
    }

    public void setSubjectType(String s) {
    }

    @Override
    public String toString() {
    }

    public AssumeRoleWithSAMLResult withAssumedRoleUser(AssumedRoleUser assumedRoleUser0) {
    }

    public AssumeRoleWithSAMLResult withAudience(String s) {
    }

    public AssumeRoleWithSAMLResult withCredentials(Credentials credentials0) {
    }

    public AssumeRoleWithSAMLResult withIssuer(String s) {
    }

    public AssumeRoleWithSAMLResult withNameQualifier(String s) {
    }

    public AssumeRoleWithSAMLResult withPackedPolicySize(Integer integer0) {
        this.packedPolicySize = integer0;
        return this;
    }

    public AssumeRoleWithSAMLResult withSubject(String s) {
    }

    public AssumeRoleWithSAMLResult withSubjectType(String s) {
    }
}

