package com.amazonaws.services.s3.model;

import java.io.Serializable;

public class AbortIncompleteMultipartUpload implements Serializable {
    private int daysAfterInitiation;

    protected AbortIncompleteMultipartUpload clone() throws CloneNotSupportedException {
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return this.clone();
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getDaysAfterInitiation() {
    }

    @Override
    public int hashCode() {
    }

    public void setDaysAfterInitiation(int v) {
        this.daysAfterInitiation = v;
    }

    public AbortIncompleteMultipartUpload withDaysAfterInitiation(int v) {
        this.setDaysAfterInitiation(v);
        return this;
    }
}

