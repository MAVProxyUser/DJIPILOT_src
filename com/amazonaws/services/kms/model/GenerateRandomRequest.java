package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GenerateRandomRequest extends AmazonWebServiceRequest implements Serializable {
    private String customKeyStoreId;
    private Integer numberOfBytes;

    @Override
    public boolean equals(Object object0) {
    }

    public String getCustomKeyStoreId() {
    }

    public Integer getNumberOfBytes() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getNumberOfBytes() == null ? 0 : this.getNumberOfBytes().hashCode();
        if(this.getCustomKeyStoreId() != null) {
            v = this.getCustomKeyStoreId().hashCode();
        }
        return (v1 + 0x1F) * 0x1F + v;
    }

    public void setCustomKeyStoreId(String s) {
    }

    public void setNumberOfBytes(Integer integer0) {
    }

    @Override
    public String toString() {
    }

    public GenerateRandomRequest withCustomKeyStoreId(String s) {
    }

    public GenerateRandomRequest withNumberOfBytes(Integer integer0) {
    }
}

