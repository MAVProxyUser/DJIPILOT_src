package com.amazonaws.services.kms.model;

import java.io.Serializable;

public class Tag implements Serializable {
    private String tagKey;
    private String tagValue;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof Tag)) {
            return false;
        }
        if(((((Tag)object0).getTagKey() == null ? 1 : 0) ^ (this.getTagKey() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((Tag)object0).getTagKey() != null && !((Tag)object0).getTagKey().equals(this.getTagKey())) {
            return false;
        }
        return ((((Tag)object0).getTagValue() == null ? 1 : 0) ^ (this.getTagValue() == null ? 1 : 0)) != 0 ? false : ((Tag)object0).getTagValue() == null || (((Tag)object0).getTagValue().equals(this.getTagValue()));
    }

    public String getTagKey() {
    }

    public String getTagValue() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getTagKey() == null ? 0 : this.getTagKey().hashCode();
        if(this.getTagValue() != null) {
            v = this.getTagValue().hashCode();
        }
        return (v1 + 0x1F) * 0x1F + v;
    }

    public void setTagKey(String s) {
    }

    public void setTagValue(String s) {
    }

    @Override
    public String toString() {
    }

    public Tag withTagKey(String s) {
    }

    public Tag withTagValue(String s) {
    }
}

