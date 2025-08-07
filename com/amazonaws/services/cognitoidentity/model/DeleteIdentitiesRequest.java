package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class DeleteIdentitiesRequest extends AmazonWebServiceRequest implements Serializable {
    private List identityIdsToDelete;

    @Override
    public boolean equals(Object object0) {
    }

    public List getIdentityIdsToDelete() {
    }

    @Override
    public int hashCode() {
        return this.getIdentityIdsToDelete() == null ? 0x1F : 0x1F + this.getIdentityIdsToDelete().hashCode();
    }

    public void setIdentityIdsToDelete(Collection collection0) {
    }

    @Override
    public String toString() {
    }

    public DeleteIdentitiesRequest withIdentityIdsToDelete(Collection collection0) {
    }

    public DeleteIdentitiesRequest withIdentityIdsToDelete(String[] arr_s) {
        if(this.getIdentityIdsToDelete() == null) {
            this.identityIdsToDelete = new ArrayList(arr_s.length);
        }
        for(int v = 0; v < arr_s.length; ++v) {
            this.identityIdsToDelete.add(arr_s[v]);
        }
        return this;
    }
}

