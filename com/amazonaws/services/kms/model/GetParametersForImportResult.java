package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Date;

public class GetParametersForImportResult implements Serializable {
    private ByteBuffer importToken;
    private String keyId;
    private Date parametersValidTo;
    private ByteBuffer publicKey;

    @Override
    public boolean equals(Object object0) {
    }

    public ByteBuffer getImportToken() {
    }

    public String getKeyId() {
    }

    public Date getParametersValidTo() {
    }

    public ByteBuffer getPublicKey() {
    }

    @Override
    public int hashCode() {
    }

    public void setImportToken(ByteBuffer byteBuffer0) {
        this.importToken = byteBuffer0;
    }

    public void setKeyId(String s) {
        this.keyId = s;
    }

    public void setParametersValidTo(Date date0) {
    }

    public void setPublicKey(ByteBuffer byteBuffer0) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getKeyId() != null) {
            stringBuilder0.append("KeyId: " + this.getKeyId() + ",");
        }
        if(this.getImportToken() != null) {
            stringBuilder0.append("ImportToken: " + this.getImportToken() + ",");
        }
        if(this.getPublicKey() != null) {
            stringBuilder0.append("PublicKey: " + this.getPublicKey() + ",");
        }
        if(this.getParametersValidTo() != null) {
            stringBuilder0.append("ParametersValidTo: " + this.getParametersValidTo());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public GetParametersForImportResult withImportToken(ByteBuffer byteBuffer0) {
    }

    public GetParametersForImportResult withKeyId(String s) {
        this.keyId = s;
        return this;
    }

    public GetParametersForImportResult withParametersValidTo(Date date0) {
        this.parametersValidTo = date0;
        return this;
    }

    public GetParametersForImportResult withPublicKey(ByteBuffer byteBuffer0) {
    }
}

