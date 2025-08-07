package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class ListResourceTagsResult implements Serializable {
    private String nextMarker;
    private List tags;
    private Boolean truncated;

    @Override
    public boolean equals(Object object0) {
    }

    public String getNextMarker() {
    }

    public List getTags() {
    }

    public Boolean getTruncated() {
        return this.truncated;
    }

    @Override
    public int hashCode() {
    }

    public Boolean isTruncated() {
    }

    public void setNextMarker(String s) {
    }

    public void setTags(Collection collection0) {
    }

    public void setTruncated(Boolean boolean0) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getTags() != null) {
            stringBuilder0.append("Tags: " + this.getTags() + ",");
        }
        if(this.getNextMarker() != null) {
            stringBuilder0.append("NextMarker: " + this.getNextMarker() + ",");
        }
        if(this.getTruncated() != null) {
            stringBuilder0.append("Truncated: " + this.getTruncated());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public ListResourceTagsResult withNextMarker(String s) {
    }

    public ListResourceTagsResult withTags(Collection collection0) {
    }

    public ListResourceTagsResult withTags(Tag[] arr_tag) {
    }

    public ListResourceTagsResult withTruncated(Boolean boolean0) {
    }
}

