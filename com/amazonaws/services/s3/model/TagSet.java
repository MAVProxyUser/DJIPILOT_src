package com.amazonaws.services.s3.model;

import java.util.HashMap;
import java.util.Map;

public class TagSet {
    private Map tags;

    public TagSet() {
    }

    public TagSet(Map map0) {
        this.tags = new HashMap(1);
        this.tags.putAll(map0);
    }

    public Map getAllTags() {
    }

    public String getTag(String s) {
    }

    public void setTag(String s, String s1) {
    }

    @Override
    public String toString() {
    }
}

