package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GenerateDataKeyRequest extends AmazonWebServiceRequest implements Serializable {
    private Map encryptionContext;
    private List grantTokens;
    private String keyId;
    private String keySpec;
    private Integer numberOfBytes;

    public GenerateDataKeyRequest() {
        this.encryptionContext = new HashMap();
        this.grantTokens = new ArrayList();
    }

    public GenerateDataKeyRequest addEncryptionContextEntry(String s, String s1) {
    }

    public GenerateDataKeyRequest clearEncryptionContextEntries() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof GenerateDataKeyRequest)) {
            return false;
        }
        if(((((GenerateDataKeyRequest)object0).getKeyId() == null ? 1 : 0) ^ (this.getKeyId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GenerateDataKeyRequest)object0).getKeyId() != null && !((GenerateDataKeyRequest)object0).getKeyId().equals(this.getKeyId())) {
            return false;
        }
        if(((((GenerateDataKeyRequest)object0).getEncryptionContext() == null ? 1 : 0) ^ (this.getEncryptionContext() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GenerateDataKeyRequest)object0).getEncryptionContext() != null && !((GenerateDataKeyRequest)object0).getEncryptionContext().equals(this.getEncryptionContext())) {
            return false;
        }
        if(((((GenerateDataKeyRequest)object0).getNumberOfBytes() == null ? 1 : 0) ^ (this.getNumberOfBytes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GenerateDataKeyRequest)object0).getNumberOfBytes() != null && !((GenerateDataKeyRequest)object0).getNumberOfBytes().equals(this.getNumberOfBytes())) {
            return false;
        }
        if(((((GenerateDataKeyRequest)object0).getKeySpec() == null ? 1 : 0) ^ (this.getKeySpec() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GenerateDataKeyRequest)object0).getKeySpec() != null && !((GenerateDataKeyRequest)object0).getKeySpec().equals(this.getKeySpec())) {
            return false;
        }
        return ((((GenerateDataKeyRequest)object0).getGrantTokens() == null ? 1 : 0) ^ (this.getGrantTokens() == null ? 1 : 0)) != 0 ? false : ((GenerateDataKeyRequest)object0).getGrantTokens() == null || (((GenerateDataKeyRequest)object0).getGrantTokens().equals(this.getGrantTokens()));
    }

    public Map getEncryptionContext() {
    }

    public List getGrantTokens() {
        return this.grantTokens;
    }

    public String getKeyId() {
    }

    public String getKeySpec() {
    }

    public Integer getNumberOfBytes() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getKeyId() == null ? 0 : this.getKeyId().hashCode();
        int v2 = this.getEncryptionContext() == null ? 0 : this.getEncryptionContext().hashCode();
        int v3 = this.getNumberOfBytes() == null ? 0 : this.getNumberOfBytes().hashCode();
        int v4 = this.getKeySpec() == null ? 0 : this.getKeySpec().hashCode();
        if(this.getGrantTokens() != null) {
            v = this.getGrantTokens().hashCode();
        }
        return ((((v1 + 0x1F) * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
    }

    public void setEncryptionContext(Map map0) {
    }

    public void setGrantTokens(Collection collection0) {
        if(collection0 == null) {
            this.grantTokens = null;
            return;
        }
        this.grantTokens = new ArrayList(collection0);
    }

    public void setKeyId(String s) {
    }

    public void setKeySpec(DataKeySpec dataKeySpec0) {
        this.keySpec = dataKeySpec0.toString();
    }

    public void setKeySpec(String s) {
    }

    public void setNumberOfBytes(Integer integer0) {
    }

    @Override
    public String toString() {
    }

    public GenerateDataKeyRequest withEncryptionContext(Map map0) {
    }

    public GenerateDataKeyRequest withGrantTokens(Collection collection0) {
    }

    public GenerateDataKeyRequest withGrantTokens(String[] arr_s) {
    }

    public GenerateDataKeyRequest withKeyId(String s) {
        this.keyId = s;
        return this;
    }

    public GenerateDataKeyRequest withKeySpec(DataKeySpec dataKeySpec0) {
    }

    public GenerateDataKeyRequest withKeySpec(String s) {
        this.keySpec = s;
        return this;
    }

    public GenerateDataKeyRequest withNumberOfBytes(Integer integer0) {
    }
}

