package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DisconnectCustomKeyStoreRequest extends AmazonWebServiceRequest implements Serializable {
    private String customKeyStoreId;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof DisconnectCustomKeyStoreRequest)) {
            return false;
        }
        return ((((DisconnectCustomKeyStoreRequest)object0).getCustomKeyStoreId() == null ? 1 : 0) ^ (this.getCustomKeyStoreId() == null ? 1 : 0)) != 0 ? false : ((DisconnectCustomKeyStoreRequest)object0).getCustomKeyStoreId() == null || (((DisconnectCustomKeyStoreRequest)object0).getCustomKeyStoreId().equals(this.getCustomKeyStoreId()));
    }

    public String getCustomKeyStoreId() {
    }

    @Override
    public int hashCode() {
    }

    public void setCustomKeyStoreId(String s) {
    }

    @Override
    public String toString() {
    }

    public DisconnectCustomKeyStoreRequest withCustomKeyStoreId(String s) {
    }
}

