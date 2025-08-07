package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.Date;

public class CustomKeyStoresListEntry implements Serializable {
    private String cloudHsmClusterId;
    private String connectionErrorCode;
    private String connectionState;
    private Date creationDate;
    private String customKeyStoreId;
    private String customKeyStoreName;
    private String trustAnchorCertificate;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof CustomKeyStoresListEntry)) {
            return false;
        }
        if(((((CustomKeyStoresListEntry)object0).getCustomKeyStoreId() == null ? 1 : 0) ^ (this.getCustomKeyStoreId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((CustomKeyStoresListEntry)object0).getCustomKeyStoreId() != null && !((CustomKeyStoresListEntry)object0).getCustomKeyStoreId().equals(this.getCustomKeyStoreId())) {
            return false;
        }
        if(((((CustomKeyStoresListEntry)object0).getCustomKeyStoreName() == null ? 1 : 0) ^ (this.getCustomKeyStoreName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((CustomKeyStoresListEntry)object0).getCustomKeyStoreName() != null && !((CustomKeyStoresListEntry)object0).getCustomKeyStoreName().equals(this.getCustomKeyStoreName())) {
            return false;
        }
        if(((((CustomKeyStoresListEntry)object0).getCloudHsmClusterId() == null ? 1 : 0) ^ (this.getCloudHsmClusterId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((CustomKeyStoresListEntry)object0).getCloudHsmClusterId() != null && !((CustomKeyStoresListEntry)object0).getCloudHsmClusterId().equals(this.getCloudHsmClusterId())) {
            return false;
        }
        if(((((CustomKeyStoresListEntry)object0).getTrustAnchorCertificate() == null ? 1 : 0) ^ (this.getTrustAnchorCertificate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((CustomKeyStoresListEntry)object0).getTrustAnchorCertificate() != null && !((CustomKeyStoresListEntry)object0).getTrustAnchorCertificate().equals(this.getTrustAnchorCertificate())) {
            return false;
        }
        if(((((CustomKeyStoresListEntry)object0).getConnectionState() == null ? 1 : 0) ^ (this.getConnectionState() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((CustomKeyStoresListEntry)object0).getConnectionState() != null && !((CustomKeyStoresListEntry)object0).getConnectionState().equals(this.getConnectionState())) {
            return false;
        }
        if(((((CustomKeyStoresListEntry)object0).getConnectionErrorCode() == null ? 1 : 0) ^ (this.getConnectionErrorCode() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((CustomKeyStoresListEntry)object0).getConnectionErrorCode() != null && !((CustomKeyStoresListEntry)object0).getConnectionErrorCode().equals(this.getConnectionErrorCode())) {
            return false;
        }
        return ((((CustomKeyStoresListEntry)object0).getCreationDate() == null ? 1 : 0) ^ (this.getCreationDate() == null ? 1 : 0)) != 0 ? false : ((CustomKeyStoresListEntry)object0).getCreationDate() == null || (((CustomKeyStoresListEntry)object0).getCreationDate().equals(this.getCreationDate()));
    }

    public String getCloudHsmClusterId() {
    }

    public String getConnectionErrorCode() {
    }

    public String getConnectionState() {
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public String getCustomKeyStoreId() {
    }

    public String getCustomKeyStoreName() {
    }

    public String getTrustAnchorCertificate() {
    }

    @Override
    public int hashCode() {
    }

    public void setCloudHsmClusterId(String s) {
        this.cloudHsmClusterId = s;
    }

    public void setConnectionErrorCode(ConnectionErrorCodeType connectionErrorCodeType0) {
    }

    public void setConnectionErrorCode(String s) {
    }

    public void setConnectionState(ConnectionStateType connectionStateType0) {
    }

    public void setConnectionState(String s) {
    }

    public void setCreationDate(Date date0) {
    }

    public void setCustomKeyStoreId(String s) {
        this.customKeyStoreId = s;
    }

    public void setCustomKeyStoreName(String s) {
    }

    public void setTrustAnchorCertificate(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getCustomKeyStoreId() != null) {
            stringBuilder0.append("CustomKeyStoreId: " + this.getCustomKeyStoreId() + ",");
        }
        if(this.getCustomKeyStoreName() != null) {
            stringBuilder0.append("CustomKeyStoreName: " + this.getCustomKeyStoreName() + ",");
        }
        if(this.getCloudHsmClusterId() != null) {
            stringBuilder0.append("CloudHsmClusterId: " + this.getCloudHsmClusterId() + ",");
        }
        if(this.getTrustAnchorCertificate() != null) {
            stringBuilder0.append("TrustAnchorCertificate: " + this.getTrustAnchorCertificate() + ",");
        }
        if(this.getConnectionState() != null) {
            stringBuilder0.append("ConnectionState: " + this.getConnectionState() + ",");
        }
        if(this.getConnectionErrorCode() != null) {
            stringBuilder0.append("ConnectionErrorCode: " + this.getConnectionErrorCode() + ",");
        }
        if(this.getCreationDate() != null) {
            stringBuilder0.append("CreationDate: " + this.getCreationDate());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public CustomKeyStoresListEntry withCloudHsmClusterId(String s) {
    }

    public CustomKeyStoresListEntry withConnectionErrorCode(ConnectionErrorCodeType connectionErrorCodeType0) {
    }

    public CustomKeyStoresListEntry withConnectionErrorCode(String s) {
    }

    public CustomKeyStoresListEntry withConnectionState(ConnectionStateType connectionStateType0) {
    }

    public CustomKeyStoresListEntry withConnectionState(String s) {
    }

    public CustomKeyStoresListEntry withCreationDate(Date date0) {
    }

    public CustomKeyStoresListEntry withCustomKeyStoreId(String s) {
    }

    public CustomKeyStoresListEntry withCustomKeyStoreName(String s) {
        this.customKeyStoreName = s;
        return this;
    }

    public CustomKeyStoresListEntry withTrustAnchorCertificate(String s) {
    }
}

