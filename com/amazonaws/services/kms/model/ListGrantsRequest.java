package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListGrantsRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;
    private Integer limit;
    private String marker;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
    }

    public Integer getLimit() {
    }

    public String getMarker() {
    }

    @Override
    public int hashCode() {
    }

    public void setKeyId(String s) {
    }

    public void setLimit(Integer integer0) {
    }

    public void setMarker(String s) {
    }

    @Override
    public String toString() {
    }

    public ListGrantsRequest withKeyId(String s) {
        this.keyId = s;
        return this;
    }

    public ListGrantsRequest withLimit(Integer integer0) {
    }

    public ListGrantsRequest withMarker(String s) {
    }
}

