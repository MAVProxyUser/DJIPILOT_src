package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

public class IdentityDescription implements Serializable {
    private Date creationDate;
    private String identityId;
    private Date lastModifiedDate;
    private List logins;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof IdentityDescription)) {
            return false;
        }
        if(((((IdentityDescription)object0).getIdentityId() == null ? 1 : 0) ^ (this.getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((IdentityDescription)object0).getIdentityId() != null && !((IdentityDescription)object0).getIdentityId().equals(this.getIdentityId())) {
            return false;
        }
        if(((((IdentityDescription)object0).getLogins() == null ? 1 : 0) ^ (this.getLogins() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((IdentityDescription)object0).getLogins() != null && !((IdentityDescription)object0).getLogins().equals(this.getLogins())) {
            return false;
        }
        if(((((IdentityDescription)object0).getCreationDate() == null ? 1 : 0) ^ (this.getCreationDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((IdentityDescription)object0).getCreationDate() != null && !((IdentityDescription)object0).getCreationDate().equals(this.getCreationDate())) {
            return false;
        }
        return ((((IdentityDescription)object0).getLastModifiedDate() == null ? 1 : 0) ^ (this.getLastModifiedDate() == null ? 1 : 0)) != 0 ? false : ((IdentityDescription)object0).getLastModifiedDate() == null || (((IdentityDescription)object0).getLastModifiedDate().equals(this.getLastModifiedDate()));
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
    }

    public void setCreationDate(Date date0) {
    }

    public void setIdentityId(String s) {
    }

    public void setLastModifiedDate(Date date0) {
    }

    public void setLogins(Collection collection0) {
        if(collection0 == null) {
            this.logins = null;
            return;
        }
        this.logins = new ArrayList(collection0);
    }

    @Override
    public String toString() {
    }

    public IdentityDescription withCreationDate(Date date0) {
    }

    public IdentityDescription withIdentityId(String s) {
    }

    public IdentityDescription withLastModifiedDate(Date date0) {
        this.lastModifiedDate = date0;
        return this;
    }

    public IdentityDescription withLogins(Collection collection0) {
    }

    public IdentityDescription withLogins(String[] arr_s) {
    }
}

