package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class GenerateDataKeyWithoutPlaintextRequest extends AmazonWebServiceRequest implements Serializable {
    private Map encryptionContext;
    private List grantTokens;
    private String keyId;
    private String keySpec;
    private Integer numberOfBytes;

    public GenerateDataKeyWithoutPlaintextRequest addEncryptionContextEntry(String s, String s1) {
    }

    public GenerateDataKeyWithoutPlaintextRequest clearEncryptionContextEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Map getEncryptionContext() {
    }

    public List getGrantTokens() {
    }

    public String getKeyId() {
        return this.keyId;
    }

    public String getKeySpec() {
    }

    public Integer getNumberOfBytes() {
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

    public void setKeySpec(DataKeySpec dataKeySpec0) {
    }

    public void setKeySpec(String s) {
    }

    public void setNumberOfBytes(Integer integer0) {
    }

    @Override
    public String toString() {
    }

    public GenerateDataKeyWithoutPlaintextRequest withEncryptionContext(Map map0) {
        this.encryptionContext = map0;
        return this;
    }

    public GenerateDataKeyWithoutPlaintextRequest withGrantTokens(Collection collection0) {
        this.setGrantTokens(collection0);
        return this;
    }

    public GenerateDataKeyWithoutPlaintextRequest withGrantTokens(String[] arr_s) {
    }

    public GenerateDataKeyWithoutPlaintextRequest withKeyId(String s) {
    }

    public GenerateDataKeyWithoutPlaintextRequest withKeySpec(DataKeySpec dataKeySpec0) {
    }

    public GenerateDataKeyWithoutPlaintextRequest withKeySpec(String s) {
    }

    public GenerateDataKeyWithoutPlaintextRequest withNumberOfBytes(Integer integer0) {
    }
}

