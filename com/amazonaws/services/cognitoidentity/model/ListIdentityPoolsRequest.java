package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListIdentityPoolsRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer maxResults;
    private String nextToken;

    @Override
    public boolean equals(Object object0) {
    }

    public Integer getMaxResults() {
    }

    public String getNextToken() {
    }

    @Override
    public int hashCode() {
    }

    public void setMaxResults(Integer integer0) {
        this.maxResults = integer0;
    }

    public void setNextToken(String s) {
    }

    @Override
    public String toString() {
    }

    public ListIdentityPoolsRequest withMaxResults(Integer integer0) {
    }

    public ListIdentityPoolsRequest withNextToken(String s) {
    }
}

