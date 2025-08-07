package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class BucketTaggingConfiguration implements Serializable {
    private List tagSets;

    public BucketTaggingConfiguration() {
    }

    public BucketTaggingConfiguration(Collection collection0) {
    }

    public List getAllTagSets() {
        return this.tagSets;
    }

    public TagSet getTagSet() {
    }

    public TagSet getTagSetAtIndex(int v) {
    }

    public void setTagSets(Collection collection0) {
    }

    @Override
    public String toString() {
    }

    public BucketTaggingConfiguration withTagSets(TagSet[] arr_tagSet) {
    }
}

