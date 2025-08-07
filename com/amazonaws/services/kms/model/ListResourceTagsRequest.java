package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListResourceTagsRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;
    private Integer limit;
    private String marker;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
        return this.keyId;
    }

    public Integer getLimit() {
    }

    public String getMarker() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getKeyId() == null ? 0 : this.getKeyId().hashCode();
        int v2 = this.getLimit() == null ? 0 : this.getLimit().hashCode();
        if(this.getMarker() != null) {
            v = this.getMarker().hashCode();
        }
        return ((v1 + 0x1F) * 0x1F + v2) * 0x1F + v;
    }

    public void setKeyId(String s) {
        this.keyId = s;
    }

    public void setLimit(Integer integer0) {
    }

    public void setMarker(String s) {
    }

    @Override
    public String toString() {
    }

    public ListResourceTagsRequest withKeyId(String s) {
    }

    public ListResourceTagsRequest withLimit(Integer integer0) {
    }

    public ListResourceTagsRequest withMarker(String s) {
    }
}

