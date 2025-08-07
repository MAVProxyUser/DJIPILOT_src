package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class AssumeRoleResult implements Serializable {
    private AssumedRoleUser assumedRoleUser;
    private Credentials credentials;
    private Integer packedPolicySize;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof AssumeRoleResult)) {
            return false;
        }
        if(((((AssumeRoleResult)object0).getCredentials() == null ? 1 : 0) ^ (this.getCredentials() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleResult)object0).getCredentials() != null && !((AssumeRoleResult)object0).getCredentials().equals(this.getCredentials())) {
            return false;
        }
        if(((((AssumeRoleResult)object0).getAssumedRoleUser() == null ? 1 : 0) ^ (this.getAssumedRoleUser() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((AssumeRoleResult)object0).getAssumedRoleUser() != null && !((AssumeRoleResult)object0).getAssumedRoleUser().equals(this.getAssumedRoleUser())) {
            return false;
        }
        return ((((AssumeRoleResult)object0).getPackedPolicySize() == null ? 1 : 0) ^ (this.getPackedPolicySize() == null ? 1 : 0)) != 0 ? false : ((AssumeRoleResult)object0).getPackedPolicySize() == null || (((AssumeRoleResult)object0).getPackedPolicySize().equals(this.getPackedPolicySize()));
    }

    public AssumedRoleUser getAssumedRoleUser() {
    }

    public Credentials getCredentials() {
        return this.credentials;
    }

    public Integer getPackedPolicySize() {
        return this.packedPolicySize;
    }

    @Override
    public int hashCode() {
    }

    public void setAssumedRoleUser(AssumedRoleUser assumedRoleUser0) {
    }

    public void setCredentials(Credentials credentials0) {
    }

    public void setPackedPolicySize(Integer integer0) {
        this.packedPolicySize = integer0;
    }

    @Override
    public String toString() {
    }

    public AssumeRoleResult withAssumedRoleUser(AssumedRoleUser assumedRoleUser0) {
    }

    public AssumeRoleResult withCredentials(Credentials credentials0) {
    }

    public AssumeRoleResult withPackedPolicySize(Integer integer0) {
    }
}

