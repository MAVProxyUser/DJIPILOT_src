package com.amazonaws.services.s3.model;

import java.io.Serializable;

public class FilterRule implements Serializable {
    private String name;
    private String value;

    public String getName() {
        return this.name;
    }

    public String getValue() {
    }

    public void setName(String s) {
        if(s != null) {
            this.name = s;
            return;
        }
        throw new IllegalArgumentException("FilterRule Name is a required argument");
    }

    public void setValue(String s) {
    }

    public FilterRule withName(String s) {
    }

    public FilterRule withValue(String s) {
    }
}

