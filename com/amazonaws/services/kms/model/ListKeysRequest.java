package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListKeysRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer limit;
    private String marker;

    @Override
    public boolean equals(Object object0) {
    }

    public Integer getLimit() {
        return this.limit;
    }

    public String getMarker() {
        return this.marker;
    }

    @Override
    public int hashCode() {
    }

    public void setLimit(Integer integer0) {
        this.limit = integer0;
    }

    public void setMarker(String s) {
    }

    @Override
    public String toString() {
    }

    public ListKeysRequest withLimit(Integer integer0) {
    }

    public ListKeysRequest withMarker(String s) {
    }
}

