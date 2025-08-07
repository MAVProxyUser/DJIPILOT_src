package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class UpdateCustomKeyStoreRequest extends AmazonWebServiceRequest implements Serializable {
    private String cloudHsmClusterId;
    private String customKeyStoreId;
    private String keyStorePassword;
    private String newCustomKeyStoreName;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof UpdateCustomKeyStoreRequest)) {
            return false;
        }
        if(((((UpdateCustomKeyStoreRequest)object0).getCustomKeyStoreId() == null ? 1 : 0) ^ (this.getCustomKeyStoreId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((UpdateCustomKeyStoreRequest)object0).getCustomKeyStoreId() != null && !((UpdateCustomKeyStoreRequest)object0).getCustomKeyStoreId().equals(this.getCustomKeyStoreId())) {
            return false;
        }
        if(((((UpdateCustomKeyStoreRequest)object0).getNewCustomKeyStoreName() == null ? 1 : 0) ^ (this.getNewCustomKeyStoreName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((UpdateCustomKeyStoreRequest)object0).getNewCustomKeyStoreName() != null && !((UpdateCustomKeyStoreRequest)object0).getNewCustomKeyStoreName().equals(this.getNewCustomKeyStoreName())) {
            return false;
        }
        if(((((UpdateCustomKeyStoreRequest)object0).getKeyStorePassword() == null ? 1 : 0) ^ (this.getKeyStorePassword() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((UpdateCustomKeyStoreRequest)object0).getKeyStorePassword() != null && !((UpdateCustomKeyStoreRequest)object0).getKeyStorePassword().equals(this.getKeyStorePassword())) {
            return false;
        }
        return ((((UpdateCustomKeyStoreRequest)object0).getCloudHsmClusterId() == null ? 1 : 0) ^ (this.getCloudHsmClusterId() == null ? 1 : 0)) != 0 ? false : ((UpdateCustomKeyStoreRequest)object0).getCloudHsmClusterId() == null || (((UpdateCustomKeyStoreRequest)object0).getCloudHsmClusterId().equals(this.getCloudHsmClusterId()));
    }

    public String getCloudHsmClusterId() {
    }

    public String getCustomKeyStoreId() {
    }

    public String getKeyStorePassword() {
        return this.keyStorePassword;
    }

    public String getNewCustomKeyStoreName() {
    }

    @Override
    public int hashCode() {
    }

    public void setCloudHsmClusterId(String s) {
    }

    public void setCustomKeyStoreId(String s) {
    }

    public void setKeyStorePassword(String s) {
    }

    public void setNewCustomKeyStoreName(String s) {
        this.newCustomKeyStoreName = s;
    }

    @Override
    public String toString() {
    }

    public UpdateCustomKeyStoreRequest withCloudHsmClusterId(String s) {
    }

    public UpdateCustomKeyStoreRequest withCustomKeyStoreId(String s) {
    }

    public UpdateCustomKeyStoreRequest withKeyStorePassword(String s) {
    }

    public UpdateCustomKeyStoreRequest withNewCustomKeyStoreName(String s) {
        this.newCustomKeyStoreName = s;
        return this;
    }
}

