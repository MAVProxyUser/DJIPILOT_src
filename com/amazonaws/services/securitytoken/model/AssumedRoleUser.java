package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class AssumedRoleUser implements Serializable {
    private String arn;
    private String assumedRoleId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getArn() {
    }

    public String getAssumedRoleId() {
    }

    @Override
    public int hashCode() {
    }

    public void setArn(String s) {
    }

    public void setAssumedRoleId(String s) {
        this.assumedRoleId = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getAssumedRoleId() != null) {
            stringBuilder0.append("AssumedRoleId: " + this.getAssumedRoleId() + ",");
        }
        if(this.getArn() != null) {
            stringBuilder0.append("Arn: " + this.getArn());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public AssumedRoleUser withArn(String s) {
    }

    public AssumedRoleUser withAssumedRoleId(String s) {
    }
}

