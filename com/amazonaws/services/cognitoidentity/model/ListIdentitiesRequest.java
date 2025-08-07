package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListIdentitiesRequest extends AmazonWebServiceRequest implements Serializable {
    private Boolean hideDisabled;
    private String identityPoolId;
    private Integer maxResults;
    private String nextToken;

    @Override
    public boolean equals(Object object0) {
    }

    public Boolean getHideDisabled() {
    }

    public String getIdentityPoolId() {
    }

    public Integer getMaxResults() {
        return this.maxResults;
    }

    public String getNextToken() {
    }

    @Override
    public int hashCode() {
    }

    public Boolean isHideDisabled() {
        return this.hideDisabled;
    }

    public void setHideDisabled(Boolean boolean0) {
        this.hideDisabled = boolean0;
    }

    public void setIdentityPoolId(String s) {
    }

    public void setMaxResults(Integer integer0) {
    }

    public void setNextToken(String s) {
    }

    @Override
    public String toString() {
    }

    public ListIdentitiesRequest withHideDisabled(Boolean boolean0) {
    }

    public ListIdentitiesRequest withIdentityPoolId(String s) {
    }

    public ListIdentitiesRequest withMaxResults(Integer integer0) {
    }

    public ListIdentitiesRequest withNextToken(String s) {
    }
}

