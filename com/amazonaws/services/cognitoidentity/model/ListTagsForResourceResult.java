package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.Map;

public class ListTagsForResourceResult implements Serializable {
    private Map tags;

    public ListTagsForResourceResult addTagsEntry(String s, String s1) {
    }

    public ListTagsForResourceResult clearTagsEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Map getTags() {
        return this.tags;
    }

    @Override
    public int hashCode() {
    }

    public void setTags(Map map0) {
    }

    @Override
    public String toString() {
    }

    public ListTagsForResourceResult withTags(Map map0) {
        this.tags = map0;
        return this;
    }
}

