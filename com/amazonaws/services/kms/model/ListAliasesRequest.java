package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListAliasesRequest extends AmazonWebServiceRequest implements Serializable {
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
        this.limit = integer0;
    }

    public void setMarker(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getKeyId() != null) {
            stringBuilder0.append("KeyId: " + this.getKeyId() + ",");
        }
        if(this.getLimit() != null) {
            stringBuilder0.append("Limit: " + this.getLimit() + ",");
        }
        if(this.getMarker() != null) {
            stringBuilder0.append("Marker: " + this.getMarker());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public ListAliasesRequest withKeyId(String s) {
    }

    public ListAliasesRequest withLimit(Integer integer0) {
    }

    public ListAliasesRequest withMarker(String s) {
    }
}

