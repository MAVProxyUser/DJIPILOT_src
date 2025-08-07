package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class DecryptRequest extends AmazonWebServiceRequest implements Serializable {
    private ByteBuffer ciphertextBlob;
    private String encryptionAlgorithm;
    private Map encryptionContext;
    private List grantTokens;
    private String keyId;

    public DecryptRequest addEncryptionContextEntry(String s, String s1) {
    }

    public DecryptRequest clearEncryptionContextEntries() {
        this.encryptionContext = null;
        return this;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public ByteBuffer getCiphertextBlob() {
        return this.ciphertextBlob;
    }

    public String getEncryptionAlgorithm() {
    }

    public Map getEncryptionContext() {
    }

    public List getGrantTokens() {
    }

    public String getKeyId() {
    }

    @Override
    public int hashCode() {
    }

    public void setCiphertextBlob(ByteBuffer byteBuffer0) {
        this.ciphertextBlob = byteBuffer0;
    }

    public void setEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
        this.encryptionAlgorithm = encryptionAlgorithmSpec0.toString();
    }

    public void setEncryptionAlgorithm(String s) {
    }

    public void setEncryptionContext(Map map0) {
    }

    public void setGrantTokens(Collection collection0) {
    }

    public void setKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public DecryptRequest withCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public DecryptRequest withEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
    }

    public DecryptRequest withEncryptionAlgorithm(String s) {
    }

    public DecryptRequest withEncryptionContext(Map map0) {
    }

    public DecryptRequest withGrantTokens(Collection collection0) {
    }

    public DecryptRequest withGrantTokens(String[] arr_s) {
    }

    public DecryptRequest withKeyId(String s) {
    }
}

