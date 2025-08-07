package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class UntagResourceRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;
    private List tagKeys;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
    }

    public List getTagKeys() {
    }

    @Override
    public int hashCode() {
    }

    public void setKeyId(String s) {
    }

    public void setTagKeys(Collection collection0) {
        if(collection0 == null) {
            this.tagKeys = null;
            return;
        }
        this.tagKeys = new ArrayList(collection0);
    }

    @Override
    public String toString() {
    }

    public UntagResourceRequest withKeyId(String s) {
        this.keyId = s;
        return this;
    }

    public UntagResourceRequest withTagKeys(Collection collection0) {
    }

    public UntagResourceRequest withTagKeys(String[] arr_s) {
    }
}

