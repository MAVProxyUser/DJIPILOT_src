package com.amazonaws.services.kms.model;

import java.io.Serializable;

public class AliasListEntry implements Serializable {
    private String aliasArn;
    private String aliasName;
    private String targetKeyId;

    @Override
    public boolean equals(Object object0) {
    }

    public String getAliasArn() {
    }

    public String getAliasName() {
    }

    public String getTargetKeyId() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getAliasName() == null ? 0 : this.getAliasName().hashCode();
        int v2 = this.getAliasArn() == null ? 0 : this.getAliasArn().hashCode();
        if(this.getTargetKeyId() != null) {
            v = this.getTargetKeyId().hashCode();
        }
        return ((v1 + 0x1F) * 0x1F + v2) * 0x1F + v;
    }

    public void setAliasArn(String s) {
    }

    public void setAliasName(String s) {
    }

    public void setTargetKeyId(String s) {
        this.targetKeyId = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getAliasName() != null) {
            stringBuilder0.append("AliasName: " + this.getAliasName() + ",");
        }
        if(this.getAliasArn() != null) {
            stringBuilder0.append("AliasArn: " + this.getAliasArn() + ",");
        }
        if(this.getTargetKeyId() != null) {
            stringBuilder0.append("TargetKeyId: " + this.getTargetKeyId());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public AliasListEntry withAliasArn(String s) {
        this.aliasArn = s;
        return this;
    }

    public AliasListEntry withAliasName(String s) {
    }

    public AliasListEntry withTargetKeyId(String s) {
        this.targetKeyId = s;
        return this;
    }
}

