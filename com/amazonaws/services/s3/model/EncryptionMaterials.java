package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.security.KeyPair;
import java.util.Map;
import javax.crypto.SecretKey;

public class EncryptionMaterials implements Serializable {
    private final Map desc;
    private final KeyPair keyPair;
    private final SecretKey symmetricKey;

    public EncryptionMaterials(KeyPair keyPair0) {
    }

    protected EncryptionMaterials(KeyPair keyPair0, SecretKey secretKey0) {
    }

    public EncryptionMaterials(SecretKey secretKey0) {
        this(null, secretKey0);
    }

    public EncryptionMaterials addDescription(String s, String s1) {
    }

    public EncryptionMaterials addDescriptions(Map map0) {
    }

    public EncryptionMaterialsAccessor getAccessor() {
    }

    public String getCustomerMasterKeyId() {
    }

    protected String getDescription(String s) {
        return (String)this.desc.get(s);
    }

    public KeyPair getKeyPair() {
        return this.keyPair;
    }

    public Map getMaterialsDescription() {
    }

    public SecretKey getSymmetricKey() {
    }

    public boolean isKMSEnabled() {
    }
}

