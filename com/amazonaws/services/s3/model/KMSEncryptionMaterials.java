package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.security.KeyPair;
import javax.crypto.SecretKey;

public class KMSEncryptionMaterials extends EncryptionMaterials implements Serializable {
    public static final String CUSTOMER_MASTER_KEY_ID;

    public KMSEncryptionMaterials(String s) {
    }

    @Override  // com.amazonaws.services.s3.model.EncryptionMaterials
    public String getCustomerMasterKeyId() {
    }

    @Override  // com.amazonaws.services.s3.model.EncryptionMaterials
    public final KeyPair getKeyPair() {
    }

    @Override  // com.amazonaws.services.s3.model.EncryptionMaterials
    public final SecretKey getSymmetricKey() {
    }

    @Override  // com.amazonaws.services.s3.model.EncryptionMaterials
    public final boolean isKMSEnabled() {
    }

    @Override
    public String toString() {
    }
}

