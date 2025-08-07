package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CreateGrantRequest extends AmazonWebServiceRequest implements Serializable {
    private GrantConstraints constraints;
    private List grantTokens;
    private String granteePrincipal;
    private String keyId;
    private String name;
    private List operations;
    private String retiringPrincipal;

    @Override
    public boolean equals(Object object0) {
    }

    public GrantConstraints getConstraints() {
    }

    public List getGrantTokens() {
    }

    public String getGranteePrincipal() {
    }

    public String getKeyId() {
        return this.keyId;
    }

    public String getName() {
    }

    public List getOperations() {
    }

    public String getRetiringPrincipal() {
    }

    @Override
    public int hashCode() {
    }

    public void setConstraints(GrantConstraints grantConstraints0) {
    }

    public void setGrantTokens(Collection collection0) {
    }

    public void setGranteePrincipal(String s) {
    }

    public void setKeyId(String s) {
    }

    public void setName(String s) {
    }

    public void setOperations(Collection collection0) {
    }

    public void setRetiringPrincipal(String s) {
        this.retiringPrincipal = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getKeyId() != null) {
            stringBuilder0.append("KeyId: " + this.getKeyId() + ",");
        }
        if(this.getGranteePrincipal() != null) {
            stringBuilder0.append("GranteePrincipal: " + this.getGranteePrincipal() + ",");
        }
        if(this.getRetiringPrincipal() != null) {
            stringBuilder0.append("RetiringPrincipal: " + this.getRetiringPrincipal() + ",");
        }
        if(this.getOperations() != null) {
            stringBuilder0.append("Operations: " + this.getOperations() + ",");
        }
        if(this.getConstraints() != null) {
            stringBuilder0.append("Constraints: " + this.getConstraints() + ",");
        }
        if(this.getGrantTokens() != null) {
            stringBuilder0.append("GrantTokens: " + this.getGrantTokens() + ",");
        }
        if(this.getName() != null) {
            stringBuilder0.append("Name: " + this.getName());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public CreateGrantRequest withConstraints(GrantConstraints grantConstraints0) {
    }

    public CreateGrantRequest withGrantTokens(Collection collection0) {
    }

    public CreateGrantRequest withGrantTokens(String[] arr_s) {
        if(this.getGrantTokens() == null) {
            this.grantTokens = new ArrayList(arr_s.length);
        }
        for(int v = 0; v < arr_s.length; ++v) {
            this.grantTokens.add(arr_s[v]);
        }
        return this;
    }

    public CreateGrantRequest withGranteePrincipal(String s) {
    }

    public CreateGrantRequest withKeyId(String s) {
    }

    public CreateGrantRequest withName(String s) {
    }

    public CreateGrantRequest withOperations(Collection collection0) {
        this.setOperations(collection0);
        return this;
    }

    public CreateGrantRequest withOperations(String[] arr_s) {
    }

    public CreateGrantRequest withRetiringPrincipal(String s) {
        this.retiringPrincipal = s;
        return this;
    }
}

