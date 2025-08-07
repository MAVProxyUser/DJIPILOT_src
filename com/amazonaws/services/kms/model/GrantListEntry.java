package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

public class GrantListEntry implements Serializable {
    private GrantConstraints constraints;
    private Date creationDate;
    private String grantId;
    private String granteePrincipal;
    private String issuingAccount;
    private String keyId;
    private String name;
    private List operations;
    private String retiringPrincipal;

    @Override
    public boolean equals(Object object0) {
    }

    public GrantConstraints getConstraints() {
    }

    public Date getCreationDate() {
    }

    public String getGrantId() {
    }

    public String getGranteePrincipal() {
    }

    public String getIssuingAccount() {
    }

    public String getKeyId() {
        return this.keyId;
    }

    public String getName() {
    }

    public List getOperations() {
        return this.operations;
    }

    public String getRetiringPrincipal() {
        return this.retiringPrincipal;
    }

    @Override
    public int hashCode() {
    }

    public void setConstraints(GrantConstraints grantConstraints0) {
        this.constraints = grantConstraints0;
    }

    public void setCreationDate(Date date0) {
    }

    public void setGrantId(String s) {
    }

    public void setGranteePrincipal(String s) {
    }

    public void setIssuingAccount(String s) {
    }

    public void setKeyId(String s) {
    }

    public void setName(String s) {
    }

    public void setOperations(Collection collection0) {
    }

    public void setRetiringPrincipal(String s) {
        this.retiringPrincipal = s;
    }

    @Override
    public String toString() {
    }

    public GrantListEntry withConstraints(GrantConstraints grantConstraints0) {
    }

    public GrantListEntry withCreationDate(Date date0) {
    }

    public GrantListEntry withGrantId(String s) {
    }

    public GrantListEntry withGranteePrincipal(String s) {
    }

    public GrantListEntry withIssuingAccount(String s) {
    }

    public GrantListEntry withKeyId(String s) {
    }

    public GrantListEntry withName(String s) {
    }

    public GrantListEntry withOperations(Collection collection0) {
    }

    public GrantListEntry withOperations(String[] arr_s) {
    }

    public GrantListEntry withRetiringPrincipal(String s) {
    }
}

