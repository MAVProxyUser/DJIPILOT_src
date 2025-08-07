package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetParametersForImportRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;
    private String wrappingAlgorithm;
    private String wrappingKeySpec;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
    }

    public String getWrappingAlgorithm() {
    }

    public String getWrappingKeySpec() {
    }

    @Override
    public int hashCode() {
    }

    public void setKeyId(String s) {
    }

    public void setWrappingAlgorithm(AlgorithmSpec algorithmSpec0) {
        this.wrappingAlgorithm = algorithmSpec0.toString();
    }

    public void setWrappingAlgorithm(String s) {
    }

    public void setWrappingKeySpec(WrappingKeySpec wrappingKeySpec0) {
    }

    public void setWrappingKeySpec(String s) {
        this.wrappingKeySpec = s;
    }

    @Override
    public String toString() {
    }

    public GetParametersForImportRequest withKeyId(String s) {
    }

    public GetParametersForImportRequest withWrappingAlgorithm(AlgorithmSpec algorithmSpec0) {
    }

    public GetParametersForImportRequest withWrappingAlgorithm(String s) {
    }

    public GetParametersForImportRequest withWrappingKeySpec(WrappingKeySpec wrappingKeySpec0) {
    }

    public GetParametersForImportRequest withWrappingKeySpec(String s) {
    }
}

