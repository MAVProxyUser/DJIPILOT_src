package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class EncryptRequest extends AmazonWebServiceRequest implements Serializable {
    private String encryptionAlgorithm;
    private Map encryptionContext;
    private List grantTokens;
    private String keyId;
    private ByteBuffer plaintext;

    public EncryptRequest addEncryptionContextEntry(String s, String s1) {
    }

    public EncryptRequest clearEncryptionContextEntries() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof EncryptRequest)) {
            return false;
        }
        if(((((EncryptRequest)object0).getKeyId() == null ? 1 : 0) ^ (this.getKeyId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((EncryptRequest)object0).getKeyId() != null && !((EncryptRequest)object0).getKeyId().equals(this.getKeyId())) {
            return false;
        }
        if(((((EncryptRequest)object0).getPlaintext() == null ? 1 : 0) ^ (this.getPlaintext() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((EncryptRequest)object0).getPlaintext() != null && !((EncryptRequest)object0).getPlaintext().equals(this.getPlaintext())) {
            return false;
        }
        if(((((EncryptRequest)object0).getEncryptionContext() == null ? 1 : 0) ^ (this.getEncryptionContext() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((EncryptRequest)object0).getEncryptionContext() != null && !((EncryptRequest)object0).getEncryptionContext().equals(this.getEncryptionContext())) {
            return false;
        }
        if(((((EncryptRequest)object0).getGrantTokens() == null ? 1 : 0) ^ (this.getGrantTokens() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((EncryptRequest)object0).getGrantTokens() != null && !((EncryptRequest)object0).getGrantTokens().equals(this.getGrantTokens())) {
            return false;
        }
        return ((((EncryptRequest)object0).getEncryptionAlgorithm() == null ? 1 : 0) ^ (this.getEncryptionAlgorithm() == null ? 1 : 0)) != 0 ? false : ((EncryptRequest)object0).getEncryptionAlgorithm() == null || (((EncryptRequest)object0).getEncryptionAlgorithm().equals(this.getEncryptionAlgorithm()));
    }

    public String getEncryptionAlgorithm() {
    }

    public Map getEncryptionContext() {
    }

    public List getGrantTokens() {
    }

    public String getKeyId() {
    }

    public ByteBuffer getPlaintext() {
    }

    @Override
    public int hashCode() {
    }

    public void setEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
        this.encryptionAlgorithm = encryptionAlgorithmSpec0.toString();
    }

    public void setEncryptionAlgorithm(String s) {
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
        this.keyId = s;
    }

    public void setPlaintext(ByteBuffer byteBuffer0) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getKeyId() != null) {
            stringBuilder0.append("KeyId: " + this.getKeyId() + ",");
        }
        if(this.getPlaintext() != null) {
            stringBuilder0.append("Plaintext: " + this.getPlaintext() + ",");
        }
        if(this.getEncryptionContext() != null) {
            stringBuilder0.append("EncryptionContext: " + this.getEncryptionContext() + ",");
        }
        if(this.getGrantTokens() != null) {
            stringBuilder0.append("GrantTokens: " + this.getGrantTokens() + ",");
        }
        if(this.getEncryptionAlgorithm() != null) {
            stringBuilder0.append("EncryptionAlgorithm: " + this.getEncryptionAlgorithm());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public EncryptRequest withEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
    }

    public EncryptRequest withEncryptionAlgorithm(String s) {
    }

    public EncryptRequest withEncryptionContext(Map map0) {
    }

    public EncryptRequest withGrantTokens(Collection collection0) {
    }

    public EncryptRequest withGrantTokens(String[] arr_s) {
    }

    public EncryptRequest withKeyId(String s) {
    }

    public EncryptRequest withPlaintext(ByteBuffer byteBuffer0) {
    }
}

