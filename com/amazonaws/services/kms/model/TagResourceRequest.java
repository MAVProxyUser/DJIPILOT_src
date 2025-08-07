package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TagResourceRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;
    private List tags;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof TagResourceRequest)) {
            return false;
        }
        if(((((TagResourceRequest)object0).getKeyId() == null ? 1 : 0) ^ (this.getKeyId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((TagResourceRequest)object0).getKeyId() != null && !((TagResourceRequest)object0).getKeyId().equals(this.getKeyId())) {
            return false;
        }
        return ((((TagResourceRequest)object0).getTags() == null ? 1 : 0) ^ (this.getTags() == null ? 1 : 0)) != 0 ? false : ((TagResourceRequest)object0).getTags() == null || (((TagResourceRequest)object0).getTags().equals(this.getTags()));
    }

    public String getKeyId() {
    }

    public List getTags() {
    }

    @Override
    public int hashCode() {
    }

    public void setKeyId(String s) {
        this.keyId = s;
    }

    public void setTags(Collection collection0) {
        if(collection0 == null) {
            this.tags = null;
            return;
        }
        this.tags = new ArrayList(collection0);
    }

    @Override
    public String toString() {
    }

    public TagResourceRequest withKeyId(String s) {
        this.keyId = s;
        return this;
    }

    public TagResourceRequest withTags(Collection collection0) {
    }

    public TagResourceRequest withTags(Tag[] arr_tag) {
    }
}

