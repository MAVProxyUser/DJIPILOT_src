package com.amazonaws.services.kms.model;

import java.io.Serializable;

public class GetKeyRotationStatusResult implements Serializable {
    private Boolean keyRotationEnabled;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof GetKeyRotationStatusResult)) {
            return false;
        }
        return ((((GetKeyRotationStatusResult)object0).getKeyRotationEnabled() == null ? 1 : 0) ^ (this.getKeyRotationEnabled() == null ? 1 : 0)) != 0 ? false : ((GetKeyRotationStatusResult)object0).getKeyRotationEnabled() == null || (((GetKeyRotationStatusResult)object0).getKeyRotationEnabled().equals(this.getKeyRotationEnabled()));
    }

    public Boolean getKeyRotationEnabled() {
        return this.keyRotationEnabled;
    }

    @Override
    public int hashCode() {
    }

    public Boolean isKeyRotationEnabled() {
    }

    public void setKeyRotationEnabled(Boolean boolean0) {
        this.keyRotationEnabled = boolean0;
    }

    @Override
    public String toString() {
    }

    public GetKeyRotationStatusResult withKeyRotationEnabled(Boolean boolean0) {
    }
}

