package com.amazonaws.services.s3.model;

public class EmailAddressGrantee implements Grantee {
    private String emailAddress;

    public EmailAddressGrantee(String s) {
    }

    @Override
    public boolean equals(Object object0) {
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

    @Override  // com.amazonaws.services.s3.model.Grantee
    public void setIdentifier(String s) {
        this.emailAddress = s;
    }

    @Override
    public String toString() {
    }
}

