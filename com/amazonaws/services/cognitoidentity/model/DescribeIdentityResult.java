package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

public class DescribeIdentityResult implements Serializable {
    private Date creationDate;
    private String identityId;
    private Date lastModifiedDate;
    private List logins;

    @Override
    public boolean equals(Object object0) {
    }

    public Date getCreationDate() {
    }

    public String getIdentityId() {
    }

    public Date getLastModifiedDate() {
    }

    public List getLogins() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getIdentityId() == null ? 0 : this.getIdentityId().hashCode();
        int v2 = this.getLogins() == null ? 0 : this.getLogins().hashCode();
        int v3 = this.getCreationDate() == null ? 0 : this.getCreationDate().hashCode();
        if(this.getLastModifiedDate() != null) {
            v = this.getLastModifiedDate().hashCode();
        }
        return (((v1 + 0x1F) * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    public void setCreationDate(Date date0) {
    }

    public void setIdentityId(String s) {
    }

    public void setLastModifiedDate(Date date0) {
    }

    public void setLogins(Collection collection0) {
    }

    @Override
    public String toString() {
    }

    public DescribeIdentityResult withCreationDate(Date date0) {
    }

    public DescribeIdentityResult withIdentityId(String s) {
        this.identityId = s;
        return this;
    }

    public DescribeIdentityResult withLastModifiedDate(Date date0) {
    }

    public DescribeIdentityResult withLogins(Collection collection0) {
        this.setLogins(collection0);
        return this;
    }

    public DescribeIdentityResult withLogins(String[] arr_s) {
    }
}

