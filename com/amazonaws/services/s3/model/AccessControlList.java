package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class AccessControlList implements S3RequesterChargedResult, Serializable {
    private List grantList;
    private Set grantSet;
    private boolean isRequesterCharged;
    private Owner owner;
    private static final long serialVersionUID;

    private void checkState() {
        if(this.grantSet != null && this.grantList != null) {
            throw new IllegalStateException("Both grant set and grant list cannot be null");
        }
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Set getGrants() {
    }

    public List getGrantsAsList() {
        this.checkState();
        if(this.grantList == null) {
            Set set0 = this.grantSet;
            if(set0 == null) {
                this.grantList = new LinkedList();
                return this.grantList;
            }
            this.grantList = new LinkedList(set0);
            this.grantSet = null;
        }
        return this.grantList;
    }

    public Owner getOwner() {
        return this.owner;
    }

    public void grantAllPermissions(Grant[] arr_grant) {
    }

    public void grantPermission(Grantee grantee0, Permission permission0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
        return this.isRequesterCharged;
    }

    public void revokeAllPermissions(Grantee grantee0) {
    }

    public void setOwner(Owner owner0) {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
    }

    @Override
    public String toString() {
    }
}

