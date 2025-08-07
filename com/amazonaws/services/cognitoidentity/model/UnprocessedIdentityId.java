package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;

public class UnprocessedIdentityId implements Serializable {
    private String errorCode;
    private String identityId;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof UnprocessedIdentityId)) {
            return false;
        }
        if(((((UnprocessedIdentityId)object0).getIdentityId() == null ? 1 : 0) ^ (this.getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((UnprocessedIdentityId)object0).getIdentityId() != null && !((UnprocessedIdentityId)object0).getIdentityId().equals(this.getIdentityId())) {
            return false;
        }
        return ((((UnprocessedIdentityId)object0).getErrorCode() == null ? 1 : 0) ^ (this.getErrorCode() == null ? 1 : 0)) != 0 ? false : ((UnprocessedIdentityId)object0).getErrorCode() == null || (((UnprocessedIdentityId)object0).getErrorCode().equals(this.getErrorCode()));
    }

    public String getErrorCode() {
    }

    public String getIdentityId() {
    }

    @Override
    public int hashCode() {
    }

    public void setErrorCode(ErrorCode errorCode0) {
    }

    public void setErrorCode(String s) {
    }

    public void setIdentityId(String s) {
    }

    @Override
    public String toString() {
    }

    public UnprocessedIdentityId withErrorCode(ErrorCode errorCode0) {
    }

    public UnprocessedIdentityId withErrorCode(String s) {
        this.errorCode = s;
        return this;
    }

    public UnprocessedIdentityId withIdentityId(String s) {
    }
}

