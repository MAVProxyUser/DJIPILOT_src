package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.List;

public class ObjectTagging implements Serializable {
    private List tagSet;

    public ObjectTagging(List list0) {
        this.tagSet = list0;
    }

    public List getTagSet() {
    }

    public void setTagSet(List list0) {
    }

    private ObjectTagging withTagSet(List list0) {
        this.tagSet = list0;
        return this;
    }
}

