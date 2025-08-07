package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

public class KeyMetadata implements Serializable {
    private String aWSAccountId;
    private String arn;
    private String cloudHsmClusterId;
    private Date creationDate;
    private String customKeyStoreId;
    private String customerMasterKeySpec;
    private Date deletionDate;
    private String description;
    private Boolean enabled;
    private List encryptionAlgorithms;
    private String expirationModel;
    private String keyId;
    private String keyManager;
    private String keyState;
    private String keyUsage;
    private String origin;
    private List signingAlgorithms;
    private Date validTo;

    @Override
    public boolean equals(Object object0) {
    }

    public String getAWSAccountId() {
    }

    public String getArn() {
        return this.arn;
    }

    public String getCloudHsmClusterId() {
    }

    public Date getCreationDate() {
    }

    public String getCustomKeyStoreId() {
    }

    public String getCustomerMasterKeySpec() {
    }

    public Date getDeletionDate() {
    }

    public String getDescription() {
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public List getEncryptionAlgorithms() {
    }

    public String getExpirationModel() {
    }

    public String getKeyId() {
    }

    public String getKeyManager() {
    }

    public String getKeyState() {
    }

    public String getKeyUsage() {
    }

    public String getOrigin() {
    }

    public List getSigningAlgorithms() {
    }

    public Date getValidTo() {
    }

    @Override
    public int hashCode() {
    }

    public Boolean isEnabled() {
        return this.enabled;
    }

    public void setAWSAccountId(String s) {
    }

    public void setArn(String s) {
    }

    public void setCloudHsmClusterId(String s) {
    }

    public void setCreationDate(Date date0) {
    }

    public void setCustomKeyStoreId(String s) {
    }

    public void setCustomerMasterKeySpec(CustomerMasterKeySpec customerMasterKeySpec0) {
    }

    public void setCustomerMasterKeySpec(String s) {
    }

    public void setDeletionDate(Date date0) {
    }

    public void setDescription(String s) {
    }

    public void setEnabled(Boolean boolean0) {
    }

    public void setEncryptionAlgorithms(Collection collection0) {
    }

    public void setExpirationModel(ExpirationModelType expirationModelType0) {
    }

    public void setExpirationModel(String s) {
        this.expirationModel = s;
    }

    public void setKeyId(String s) {
    }

    public void setKeyManager(KeyManagerType keyManagerType0) {
        this.keyManager = keyManagerType0.toString();
    }

    public void setKeyManager(String s) {
    }

    public void setKeyState(KeyState keyState0) {
        this.keyState = keyState0.toString();
    }

    public void setKeyState(String s) {
        this.keyState = s;
    }

    public void setKeyUsage(KeyUsageType keyUsageType0) {
    }

    public void setKeyUsage(String s) {
    }

    public void setOrigin(OriginType originType0) {
    }

    public void setOrigin(String s) {
    }

    public void setSigningAlgorithms(Collection collection0) {
    }

    public void setValidTo(Date date0) {
        this.validTo = date0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getAWSAccountId() != null) {
            stringBuilder0.append("AWSAccountId: " + this.getAWSAccountId() + ",");
        }
        if(this.getKeyId() != null) {
            stringBuilder0.append("KeyId: " + this.getKeyId() + ",");
        }
        if(this.getArn() != null) {
            stringBuilder0.append("Arn: " + this.getArn() + ",");
        }
        if(this.getCreationDate() != null) {
            stringBuilder0.append("CreationDate: " + this.getCreationDate() + ",");
        }
        if(this.getEnabled() != null) {
            stringBuilder0.append("Enabled: " + this.getEnabled() + ",");
        }
        if(this.getDescription() != null) {
            stringBuilder0.append("Description: " + this.getDescription() + ",");
        }
        if(this.getKeyUsage() != null) {
            stringBuilder0.append("KeyUsage: " + this.getKeyUsage() + ",");
        }
        if(this.getKeyState() != null) {
            stringBuilder0.append("KeyState: " + this.getKeyState() + ",");
        }
        if(this.getDeletionDate() != null) {
            stringBuilder0.append("DeletionDate: " + this.getDeletionDate() + ",");
        }
        if(this.getValidTo() != null) {
            stringBuilder0.append("ValidTo: " + this.getValidTo() + ",");
        }
        if(this.getOrigin() != null) {
            stringBuilder0.append("Origin: " + this.getOrigin() + ",");
        }
        if(this.getCustomKeyStoreId() != null) {
            stringBuilder0.append("CustomKeyStoreId: " + this.getCustomKeyStoreId() + ",");
        }
        if(this.getCloudHsmClusterId() != null) {
            stringBuilder0.append("CloudHsmClusterId: " + this.getCloudHsmClusterId() + ",");
        }
        if(this.getExpirationModel() != null) {
            stringBuilder0.append("ExpirationModel: " + this.getExpirationModel() + ",");
        }
        if(this.getKeyManager() != null) {
            stringBuilder0.append("KeyManager: " + this.getKeyManager() + ",");
        }
        if(this.getCustomerMasterKeySpec() != null) {
            stringBuilder0.append("CustomerMasterKeySpec: " + this.getCustomerMasterKeySpec() + ",");
        }
        if(this.getEncryptionAlgorithms() != null) {
            stringBuilder0.append("EncryptionAlgorithms: " + this.getEncryptionAlgorithms() + ",");
        }
        if(this.getSigningAlgorithms() != null) {
            stringBuilder0.append("SigningAlgorithms: " + this.getSigningAlgorithms());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public KeyMetadata withAWSAccountId(String s) {
    }

    public KeyMetadata withArn(String s) {
    }

    public KeyMetadata withCloudHsmClusterId(String s) {
    }

    public KeyMetadata withCreationDate(Date date0) {
    }

    public KeyMetadata withCustomKeyStoreId(String s) {
    }

    public KeyMetadata withCustomerMasterKeySpec(CustomerMasterKeySpec customerMasterKeySpec0) {
    }

    public KeyMetadata withCustomerMasterKeySpec(String s) {
    }

    public KeyMetadata withDeletionDate(Date date0) {
    }

    public KeyMetadata withDescription(String s) {
    }

    public KeyMetadata withEnabled(Boolean boolean0) {
    }

    public KeyMetadata withEncryptionAlgorithms(Collection collection0) {
        this.setEncryptionAlgorithms(collection0);
        return this;
    }

    public KeyMetadata withEncryptionAlgorithms(String[] arr_s) {
    }

    public KeyMetadata withExpirationModel(ExpirationModelType expirationModelType0) {
    }

    public KeyMetadata withExpirationModel(String s) {
    }

    public KeyMetadata withKeyId(String s) {
    }

    public KeyMetadata withKeyManager(KeyManagerType keyManagerType0) {
    }

    public KeyMetadata withKeyManager(String s) {
    }

    public KeyMetadata withKeyState(KeyState keyState0) {
    }

    public KeyMetadata withKeyState(String s) {
    }

    public KeyMetadata withKeyUsage(KeyUsageType keyUsageType0) {
    }

    public KeyMetadata withKeyUsage(String s) {
        this.keyUsage = s;
        return this;
    }

    public KeyMetadata withOrigin(OriginType originType0) {
    }

    public KeyMetadata withOrigin(String s) {
        this.origin = s;
        return this;
    }

    public KeyMetadata withSigningAlgorithms(Collection collection0) {
    }

    public KeyMetadata withSigningAlgorithms(String[] arr_s) {
    }

    public KeyMetadata withValidTo(Date date0) {
    }
}

