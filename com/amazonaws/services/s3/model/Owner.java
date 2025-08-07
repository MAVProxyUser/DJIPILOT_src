package com.amazonaws.services.s3.model;

import java.io.Serializable;

public class Owner implements Serializable {
    private String displayName;
    private String id;
    private static final long serialVersionUID;

    public Owner() {
    }

    public Owner(String s, String s1) {
        this.id = s;
        this.displayName = s1;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getDisplayName() {
    }

    public String getId() {
        return this.id;
    }

    @Override
    public int hashCode() {
    }

    public void setDisplayName(String s) {
    }

    public void setId(String s) {
    }

    @Override
    public String toString() {
        return "S3Owner [name=" + this.getDisplayName() + ",id=" + this.getId() + "]";
    }
}

