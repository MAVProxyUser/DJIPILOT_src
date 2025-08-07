package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class GenerateDataKeyPairWithoutPlaintextRequest extends AmazonWebServiceRequest implements Serializable {
    private Map encryptionContext;
    private List grantTokens;
    private String keyId;
    private String keyPairSpec;

    public GenerateDataKeyPairWithoutPlaintextRequest addEncryptionContextEntry(String s, String s1) {
    }

    public GenerateDataKeyPairWithoutPlaintextRequest clearEncryptionContextEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Map getEncryptionContext() {
    }

    public List getGrantTokens() {
    }

    public String getKeyId() {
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
    }

    public GenerateDataKeyPairWithoutPlaintextRequest withEncryptionContext(Map map0) {
    }

    public GenerateDataKeyPairWithoutPlaintextRequest withGrantTokens(Collection collection0) {
    }

    public GenerateDataKeyPairWithoutPlaintextRequest withGrantTokens(String[] arr_s) {
    }

    public GenerateDataKeyPairWithoutPlaintextRequest withKeyId(String s) {
    }

    public GenerateDataKeyPairWithoutPlaintextRequest withKeyPairSpec(DataKeyPairSpec dataKeyPairSpec0) {
    }

    public GenerateDataKeyPairWithoutPlaintextRequest withKeyPairSpec(String s) {
    }
}

