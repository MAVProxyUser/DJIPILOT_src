package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class GenerateDataKeyPairRequest extends AmazonWebServiceRequest implements Serializable {
    private Map encryptionContext;
    private List grantTokens;
    private String keyId;
    private String keyPairSpec;

    public GenerateDataKeyPairRequest addEncryptionContextEntry(String s, String s1) {
    }

    public GenerateDataKeyPairRequest clearEncryptionContextEntries() {
        this.encryptionContext = null;
        return this;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof GenerateDataKeyPairRequest)) {
            return false;
        }
        if(((((GenerateDataKeyPairRequest)object0).getEncryptionContext() == null ? 1 : 0) ^ (this.getEncryptionContext() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GenerateDataKeyPairRequest)object0).getEncryptionContext() != null && !((GenerateDataKeyPairRequest)object0).getEncryptionContext().equals(this.getEncryptionContext())) {
            return false;
        }
        if(((((GenerateDataKeyPairRequest)object0).getKeyId() == null ? 1 : 0) ^ (this.getKeyId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GenerateDataKeyPairRequest)object0).getKeyId() != null && !((GenerateDataKeyPairRequest)object0).getKeyId().equals(this.getKeyId())) {
            return false;
        }
        if(((((GenerateDataKeyPairRequest)object0).getKeyPairSpec() == null ? 1 : 0) ^ (this.getKeyPairSpec() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((GenerateDataKeyPairRequest)object0).getKeyPairSpec() != null && !((GenerateDataKeyPairRequest)object0).getKeyPairSpec().equals(this.getKeyPairSpec())) {
            return false;
        }
        return ((((GenerateDataKeyPairRequest)object0).getGrantTokens() == null ? 1 : 0) ^ (this.getGrantTokens() == null ? 1 : 0)) != 0 ? false : ((GenerateDataKeyPairRequest)object0).getGrantTokens() == null || (((GenerateDataKeyPairRequest)object0).getGrantTokens().equals(this.getGrantTokens()));
    }

    public Map getEncryptionContext() {
    }

    public List getGrantTokens() {
        return this.grantTokens;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public String getKeyPairSpec() {
    }

    @Override
    public int hashCode() {
    }

    public void setEncryptionContext(Map map0) {
    }

    public void setGrantTokens(Collection collection0) {
    }

    public void setKeyId(String s) {
    }

    public void setKeyPairSpec(DataKeyPairSpec dataKeyPairSpec0) {
    }

    public void setKeyPairSpec(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getEncryptionContext() != null) {
            stringBuilder0.append("EncryptionContext: " + this.getEncryptionContext() + ",");
        }
        if(this.getKeyId() != null) {
            stringBuilder0.append("KeyId: " + this.getKeyId() + ",");
        }
        if(this.getKeyPairSpec() != null) {
            stringBuilder0.append("KeyPairSpec: " + this.getKeyPairSpec() + ",");
        }
        if(this.getGrantTokens() != null) {
            stringBuilder0.append("GrantTokens: " + this.getGrantTokens());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public GenerateDataKeyPairRequest withEncryptionContext(Map map0) {
        this.encryptionContext = map0;
        return this;
    }

    public GenerateDataKeyPairRequest withGrantTokens(Collection collection0) {
    }

    public GenerateDataKeyPairRequest withGrantTokens(String[] arr_s) {
    }

    public GenerateDataKeyPairRequest withKeyId(String s) {
    }

    public GenerateDataKeyPairRequest withKeyPairSpec(DataKeyPairSpec dataKeyPairSpec0) {
    }

    public GenerateDataKeyPairRequest withKeyPairSpec(String s) {
    }
}

