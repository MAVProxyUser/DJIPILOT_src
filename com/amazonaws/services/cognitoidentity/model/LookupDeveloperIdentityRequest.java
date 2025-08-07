package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class LookupDeveloperIdentityRequest extends AmazonWebServiceRequest implements Serializable {
    private String developerUserIdentifier;
    private String identityId;
    private String identityPoolId;
    private Integer maxResults;
    private String nextToken;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof LookupDeveloperIdentityRequest)) {
            return false;
        }
        if(((((LookupDeveloperIdentityRequest)object0).getIdentityPoolId() == null ? 1 : 0) ^ (this.getIdentityPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((LookupDeveloperIdentityRequest)object0).getIdentityPoolId() != null && !((LookupDeveloperIdentityRequest)object0).getIdentityPoolId().equals(this.getIdentityPoolId())) {
            return false;
        }
        if(((((LookupDeveloperIdentityRequest)object0).getIdentityId() == null ? 1 : 0) ^ (this.getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((LookupDeveloperIdentityRequest)object0).getIdentityId() != null && !((LookupDeveloperIdentityRequest)object0).getIdentityId().equals(this.getIdentityId())) {
            return false;
        }
        if(((((LookupDeveloperIdentityRequest)object0).getDeveloperUserIdentifier() == null ? 1 : 0) ^ (this.getDeveloperUserIdentifier() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((LookupDeveloperIdentityRequest)object0).getDeveloperUserIdentifier() != null && !((LookupDeveloperIdentityRequest)object0).getDeveloperUserIdentifier().equals(this.getDeveloperUserIdentifier())) {
            return false;
        }
        if(((((LookupDeveloperIdentityRequest)object0).getMaxResults() == null ? 1 : 0) ^ (this.getMaxResults() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((LookupDeveloperIdentityRequest)object0).getMaxResults() != null && !((LookupDeveloperIdentityRequest)object0).getMaxResults().equals(this.getMaxResults())) {
            return false;
        }
        return ((((LookupDeveloperIdentityRequest)object0).getNextToken() == null ? 1 : 0) ^ (this.getNextToken() == null ? 1 : 0)) != 0 ? false : ((LookupDeveloperIdentityRequest)object0).getNextToken() == null || (((LookupDeveloperIdentityRequest)object0).getNextToken().equals(this.getNextToken()));
    }

    public String getDeveloperUserIdentifier() {
    }

    public String getIdentityId() {
    }

    public String getIdentityPoolId() {
    }

    public Integer getMaxResults() {
    }

    public String getNextToken() {
    }

    @Override
    public int hashCode() {
    }

    public void setDeveloperUserIdentifier(String s) {
    }

    public void setIdentityId(String s) {
    }

    public void setIdentityPoolId(String s) {
    }

    public void setMaxResults(Integer integer0) {
    }

    public void setNextToken(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getIdentityPoolId() != null) {
            stringBuilder0.append("IdentityPoolId: " + this.getIdentityPoolId() + ",");
        }
        if(this.getIdentityId() != null) {
            stringBuilder0.append("IdentityId: " + this.getIdentityId() + ",");
        }
        if(this.getDeveloperUserIdentifier() != null) {
            stringBuilder0.append("DeveloperUserIdentifier: " + this.getDeveloperUserIdentifier() + ",");
        }
        if(this.getMaxResults() != null) {
            stringBuilder0.append("MaxResults: " + this.getMaxResults() + ",");
        }
        if(this.getNextToken() != null) {
            stringBuilder0.append("NextToken: " + this.getNextToken());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public LookupDeveloperIdentityRequest withDeveloperUserIdentifier(String s) {
    }

    public LookupDeveloperIdentityRequest withIdentityId(String s) {
    }

    public LookupDeveloperIdentityRequest withIdentityPoolId(String s) {
    }

    public LookupDeveloperIdentityRequest withMaxResults(Integer integer0) {
    }

    public LookupDeveloperIdentityRequest withNextToken(String s) {
    }
}

