package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Map;

public class TagResourceRequest extends AmazonWebServiceRequest implements Serializable {
    private String resourceArn;
    private Map tags;

    public TagResourceRequest addTagsEntry(String s, String s1) {
    }

    public TagResourceRequest clearTagsEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getResourceArn() {
    }

    public Map getTags() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getResourceArn() == null ? 0 : this.getResourceArn().hashCode();
        if(this.getTags() != null) {
            v = this.getTags().hashCode();
        }
        return (v1 + 0x1F) * 0x1F + v;
    }

    public void setResourceArn(String s) {
    }

    public void setTags(Map map0) {
        this.tags = map0;
    }

    @Override
    public String toString() {
    }

    public TagResourceRequest withResourceArn(String s) {
    }

    public TagResourceRequest withTags(Map map0) {
    }
}

