package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListTagsForResourceRequest extends AmazonWebServiceRequest implements Serializable {
    private String resourceArn;

    @Override
    public boolean equals(Object object0) {
    }

    public String getResourceArn() {
        return this.resourceArn;
    }

    @Override
    public int hashCode() {
    }

    public void setResourceArn(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getResourceArn() != null) {
            stringBuilder0.append("ResourceArn: " + this.getResourceArn());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public ListTagsForResourceRequest withResourceArn(String s) {
    }
}

