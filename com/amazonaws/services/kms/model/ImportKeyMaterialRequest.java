package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Date;

public class ImportKeyMaterialRequest extends AmazonWebServiceRequest implements Serializable {
    private ByteBuffer encryptedKeyMaterial;
    private String expirationModel;
    private ByteBuffer importToken;
    private String keyId;
    private Date validTo;

    @Override
    public boolean equals(Object object0) {
    }

    public ByteBuffer getEncryptedKeyMaterial() {
    }

    public String getExpirationModel() {
        return this.expirationModel;
    }

    public ByteBuffer getImportToken() {
    }

    public String getKeyId() {
    }

    public Date getValidTo() {
        return this.validTo;
    }

    @Override
    public int hashCode() {
    }

    public void setEncryptedKeyMaterial(ByteBuffer byteBuffer0) {
    }

    public void setExpirationModel(ExpirationModelType expirationModelType0) {
    }

    public void setExpirationModel(String s) {
    }

    public void setImportToken(ByteBuffer byteBuffer0) {
        this.importToken = byteBuffer0;
    }

    public void setKeyId(String s) {
    }

    public void setValidTo(Date date0) {
    }

    @Override
    public String toString() {
    }

    public ImportKeyMaterialRequest withEncryptedKeyMaterial(ByteBuffer byteBuffer0) {
    }

    public ImportKeyMaterialRequest withExpirationModel(ExpirationModelType expirationModelType0) {
        this.expirationModel = expirationModelType0.toString();
        return this;
    }

    public ImportKeyMaterialRequest withExpirationModel(String s) {
    }

    public ImportKeyMaterialRequest withImportToken(ByteBuffer byteBuffer0) {
    }

    public ImportKeyMaterialRequest withKeyId(String s) {
    }

    public ImportKeyMaterialRequest withValidTo(Date date0) {
    }
}

