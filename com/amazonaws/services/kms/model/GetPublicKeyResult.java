package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GetPublicKeyResult implements Serializable {
    private String customerMasterKeySpec;
    private List encryptionAlgorithms;
    private String keyId;
    private String keyUsage;
    private ByteBuffer publicKey;
    private List signingAlgorithms;

    @Override
    public boolean equals(Object object0) {
    }

    public String getCustomerMasterKeySpec() {
    }

    public List getEncryptionAlgorithms() {
        return this.encryptionAlgorithms;
    }

    public String getKeyId() {
    }

    public String getKeyUsage() {
        return this.keyUsage;
    }

    public ByteBuffer getPublicKey() {
        return this.publicKey;
    }

    public List getSigningAlgorithms() {
    }

    @Override
    public int hashCode() {
    }

    public void setCustomerMasterKeySpec(CustomerMasterKeySpec customerMasterKeySpec0) {
    }

    public void setCustomerMasterKeySpec(String s) {
    }

    public void setEncryptionAlgorithms(Collection collection0) {
    }

    public void setKeyId(String s) {
    }

    public void setKeyUsage(KeyUsageType keyUsageType0) {
        this.keyUsage = keyUsageType0.toString();
    }

    public void setKeyUsage(String s) {
    }

    public void setPublicKey(ByteBuffer byteBuffer0) {
    }

    public void setSigningAlgorithms(Collection collection0) {
        if(collection0 == null) {
            this.signingAlgorithms = null;
            return;
        }
        this.signingAlgorithms = new ArrayList(collection0);
    }

    @Override
    public String toString() {
    }

    public GetPublicKeyResult withCustomerMasterKeySpec(CustomerMasterKeySpec customerMasterKeySpec0) {
    }

    public GetPublicKeyResult withCustomerMasterKeySpec(String s) {
    }

    public GetPublicKeyResult withEncryptionAlgorithms(Collection collection0) {
        this.setEncryptionAlgorithms(collection0);
        return this;
    }

    public GetPublicKeyResult withEncryptionAlgorithms(String[] arr_s) {
    }

    public GetPublicKeyResult withKeyId(String s) {
        this.keyId = s;
        return this;
    }

    public GetPublicKeyResult withKeyUsage(KeyUsageType keyUsageType0) {
        this.keyUsage = keyUsageType0.toString();
        return this;
    }

    public GetPublicKeyResult withKeyUsage(String s) {
    }

    public GetPublicKeyResult withPublicKey(ByteBuffer byteBuffer0) {
    }

    public GetPublicKeyResult withSigningAlgorithms(Collection collection0) {
    }

    public GetPublicKeyResult withSigningAlgorithms(String[] arr_s) {
    }
}

