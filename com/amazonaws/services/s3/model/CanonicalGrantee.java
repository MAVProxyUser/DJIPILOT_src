package com.amazonaws.services.s3.model;

import java.io.Serializable;

public class CanonicalGrantee implements Grantee, Serializable {
    private String displayName;
    private String id;

    public CanonicalGrantee(String s) {
        this.id = null;
        this.displayName = null;
        this.setIdentifier(s);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getDisplayName() {
    }

    @Override  // com.amazonaws.services.s3.model.Grantee
    public String getIdentifier() {
    }

    @Override  // com.amazonaws.services.s3.model.Grantee
    public String getTypeIdentifier() {
    }

    @Override
    public int hashCode() {
    }

    public void setDisplayName(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.Grantee
    public void setIdentifier(String s) {
    }
}

