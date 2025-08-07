package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CreateKeyRequest extends AmazonWebServiceRequest implements Serializable {
    private Boolean bypassPolicyLockoutSafetyCheck;
    private String customKeyStoreId;
    private String customerMasterKeySpec;
    private String description;
    private String keyUsage;
    private String origin;
    private String policy;
    private List tags;

    public CreateKeyRequest() {
        this.tags = new ArrayList();
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Boolean getBypassPolicyLockoutSafetyCheck() {
    }

    public String getCustomKeyStoreId() {
    }

    public String getCustomerMasterKeySpec() {
        return this.customerMasterKeySpec;
    }

    public String getDescription() {
    }

    public String getKeyUsage() {
        return this.keyUsage;
    }

    public String getOrigin() {
    }

    public String getPolicy() {
        return this.policy;
    }

    public List getTags() {
        return this.tags;
    }

    @Override
    public int hashCode() {
    }

    public Boolean isBypassPolicyLockoutSafetyCheck() {
    }

    public void setBypassPolicyLockoutSafetyCheck(Boolean boolean0) {
    }

    public void setCustomKeyStoreId(String s) {
        this.customKeyStoreId = s;
    }

    public void setCustomerMasterKeySpec(CustomerMasterKeySpec customerMasterKeySpec0) {
    }

    public void setCustomerMasterKeySpec(String s) {
    }

    public void setDescription(String s) {
    }

    public void setKeyUsage(KeyUsageType keyUsageType0) {
    }

    public void setKeyUsage(String s) {
        this.keyUsage = s;
    }

    public void setOrigin(OriginType originType0) {
        this.origin = originType0.toString();
    }

    public void setOrigin(String s) {
    }

    public void setPolicy(String s) {
    }

    public void setTags(Collection collection0) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getPolicy() != null) {
            stringBuilder0.append("Policy: " + this.getPolicy() + ",");
        }
        if(this.getDescription() != null) {
            stringBuilder0.append("Description: " + this.getDescription() + ",");
        }
        if(this.getKeyUsage() != null) {
            stringBuilder0.append("KeyUsage: " + this.getKeyUsage() + ",");
        }
        if(this.getCustomerMasterKeySpec() != null) {
            stringBuilder0.append("CustomerMasterKeySpec: " + this.getCustomerMasterKeySpec() + ",");
        }
        if(this.getOrigin() != null) {
            stringBuilder0.append("Origin: " + this.getOrigin() + ",");
        }
        if(this.getCustomKeyStoreId() != null) {
            stringBuilder0.append("CustomKeyStoreId: " + this.getCustomKeyStoreId() + ",");
        }
        if(this.getBypassPolicyLockoutSafetyCheck() != null) {
            stringBuilder0.append("BypassPolicyLockoutSafetyCheck: " + this.getBypassPolicyLockoutSafetyCheck() + ",");
        }
        if(this.getTags() != null) {
            stringBuilder0.append("Tags: " + this.getTags());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public CreateKeyRequest withBypassPolicyLockoutSafetyCheck(Boolean boolean0) {
    }

    public CreateKeyRequest withCustomKeyStoreId(String s) {
    }

    public CreateKeyRequest withCustomerMasterKeySpec(CustomerMasterKeySpec customerMasterKeySpec0) {
        this.customerMasterKeySpec = customerMasterKeySpec0.toString();
        return this;
    }

    public CreateKeyRequest withCustomerMasterKeySpec(String s) {
    }

    public CreateKeyRequest withDescription(String s) {
    }

    public CreateKeyRequest withKeyUsage(KeyUsageType keyUsageType0) {
    }

    public CreateKeyRequest withKeyUsage(String s) {
    }

    public CreateKeyRequest withOrigin(OriginType originType0) {
    }

    public CreateKeyRequest withOrigin(String s) {
        this.origin = s;
        return this;
    }

    public CreateKeyRequest withPolicy(String s) {
        this.policy = s;
        return this;
    }

    public CreateKeyRequest withTags(Collection collection0) {
    }

    public CreateKeyRequest withTags(Tag[] arr_tag) {
    }
}

