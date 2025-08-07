package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListRetirableGrantsRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer limit;
    private String marker;
    private String retiringPrincipal;

    @Override
    public boolean equals(Object object0) {
    }

    public Integer getLimit() {
    }

    public String getMarker() {
    }

    public String getRetiringPrincipal() {
    }

    @Override
    public int hashCode() {
    }

    public void setLimit(Integer integer0) {
    }

    public void setMarker(String s) {
    }

    public void setRetiringPrincipal(String s) {
        this.retiringPrincipal = s;
    }

    @Override
    public String toString() {
    }

    public ListRetirableGrantsRequest withLimit(Integer integer0) {
    }

    public ListRetirableGrantsRequest withMarker(String s) {
    }

    public ListRetirableGrantsRequest withRetiringPrincipal(String s) {
    }
}

