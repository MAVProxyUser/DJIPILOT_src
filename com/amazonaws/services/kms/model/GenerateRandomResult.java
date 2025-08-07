package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.nio.ByteBuffer;

public class GenerateRandomResult implements Serializable {
    private ByteBuffer plaintext;

    @Override
    public boolean equals(Object object0) {
    }

    public ByteBuffer getPlaintext() {
    }

    @Override
    public int hashCode() {
    }

    public void setPlaintext(ByteBuffer byteBuffer0) {
        this.plaintext = byteBuffer0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getPlaintext() != null) {
            stringBuilder0.append("Plaintext: " + this.getPlaintext());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public GenerateRandomResult withPlaintext(ByteBuffer byteBuffer0) {
    }
}

