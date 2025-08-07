package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class DeleteIdentitiesResult implements Serializable {
    private List unprocessedIdentityIds;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof DeleteIdentitiesResult)) {
            return false;
        }
        return ((((DeleteIdentitiesResult)object0).getUnprocessedIdentityIds() == null ? 1 : 0) ^ (this.getUnprocessedIdentityIds() == null ? 1 : 0)) != 0 ? false : ((DeleteIdentitiesResult)object0).getUnprocessedIdentityIds() == null || (((DeleteIdentitiesResult)object0).getUnprocessedIdentityIds().equals(this.getUnprocessedIdentityIds()));
    }

    public List getUnprocessedIdentityIds() {
    }

    @Override
    public int hashCode() {
    }

    public void setUnprocessedIdentityIds(Collection collection0) {
    }

    @Override
    public String toString() {
    }

    public DeleteIdentitiesResult withUnprocessedIdentityIds(Collection collection0) {
    }

    public DeleteIdentitiesResult withUnprocessedIdentityIds(UnprocessedIdentityId[] arr_unprocessedIdentityId) {
    }
}

