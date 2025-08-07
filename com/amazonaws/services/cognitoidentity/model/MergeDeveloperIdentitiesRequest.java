package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class MergeDeveloperIdentitiesRequest extends AmazonWebServiceRequest implements Serializable {
    private String destinationUserIdentifier;
    private String developerProviderName;
    private String identityPoolId;
    private String sourceUserIdentifier;

    @Override
    public boolean equals(Object object0) {
    }

    public String getDestinationUserIdentifier() {
        return this.destinationUserIdentifier;
    }

    public String getDeveloperProviderName() {
    }

    public String getIdentityPoolId() {
    }

    public String getSourceUserIdentifier() {
    }

    @Override
    public int hashCode() {
    }

    public void setDestinationUserIdentifier(String s) {
    }

    public void setDeveloperProviderName(String s) {
        this.developerProviderName = s;
    }

    public void setIdentityPoolId(String s) {
        this.identityPoolId = s;
    }

    public void setSourceUserIdentifier(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getSourceUserIdentifier() != null) {
            stringBuilder0.append("SourceUserIdentifier: " + this.getSourceUserIdentifier() + ",");
        }
        if(this.getDestinationUserIdentifier() != null) {
            stringBuilder0.append("DestinationUserIdentifier: " + this.getDestinationUserIdentifier() + ",");
        }
        if(this.getDeveloperProviderName() != null) {
            stringBuilder0.append("DeveloperProviderName: " + this.getDeveloperProviderName() + ",");
        }
        if(this.getIdentityPoolId() != null) {
            stringBuilder0.append("IdentityPoolId: " + this.getIdentityPoolId());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public MergeDeveloperIdentitiesRequest withDestinationUserIdentifier(String s) {
    }

    public MergeDeveloperIdentitiesRequest withDeveloperProviderName(String s) {
        this.developerProviderName = s;
        return this;
    }

    public MergeDeveloperIdentitiesRequest withIdentityPoolId(String s) {
    }

    public MergeDeveloperIdentitiesRequest withSourceUserIdentifier(String s) {
        this.sourceUserIdentifier = s;
        return this;
    }
}

