package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class Tag implements Serializable {
    private String key;
    private String value;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public int hashCode() {
    }

    public void setKey(String s) {
    }

    public void setValue(String s) {
    }

    @Override
    public String toString() {
    }

    public Tag withKey(String s) {
    }

    public Tag withValue(String s) {
    }
}

