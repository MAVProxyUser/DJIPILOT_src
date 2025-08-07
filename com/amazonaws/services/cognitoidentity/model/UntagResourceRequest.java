package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public class UntagResourceRequest extends AmazonWebServiceRequest implements Serializable {
    private String resourceArn;
    private List tagKeys;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof UntagResourceRequest)) {
            return false;
        }
        if(((((UntagResourceRequest)object0).getResourceArn() == null ? 1 : 0) ^ (this.getResourceArn() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((UntagResourceRequest)object0).getResourceArn() != null && !((UntagResourceRequest)object0).getResourceArn().equals(this.getResourceArn())) {
            return false;
        }
        return ((((UntagResourceRequest)object0).getTagKeys() == null ? 1 : 0) ^ (this.getTagKeys() == null ? 1 : 0)) != 0 ? false : ((UntagResourceRequest)object0).getTagKeys() == null || (((UntagResourceRequest)object0).getTagKeys().equals(this.getTagKeys()));
    }

    public String getResourceArn() {
    }

    public List getTagKeys() {
        return this.tagKeys;
    }

    @Override
    public int hashCode() {
    }

    public void setResourceArn(String s) {
    }

    public void setTagKeys(Collection collection0) {
    }

    @Override
    public String toString() {
    }

    public UntagResourceRequest withResourceArn(String s) {
    }

    public UntagResourceRequest withTagKeys(Collection collection0) {
        this.setTagKeys(collection0);
        return this;
    }

    public UntagResourceRequest withTagKeys(String[] arr_s) {
    }
}

