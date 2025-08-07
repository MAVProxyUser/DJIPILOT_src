package com.amazonaws.services.kms.model;

import java.io.Serializable;

public class VerifyResult implements Serializable {
    private String keyId;
    private Boolean signatureValid;
    private String signingAlgorithm;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
    }

    public Boolean getSignatureValid() {
    }

    public String getSigningAlgorithm() {
    }

    @Override
    public int hashCode() {
    }

    public Boolean isSignatureValid() {
    }

    public void setKeyId(String s) {
    }

    public void setSignatureValid(Boolean boolean0) {
    }

    public void setSigningAlgorithm(SigningAlgorithmSpec signingAlgorithmSpec0) {
    }

    public void setSigningAlgorithm(String s) {
    }

    @Override
    public String toString() {
    }

    public VerifyResult withKeyId(String s) {
    }

    public VerifyResult withSignatureValid(Boolean boolean0) {
    }

    public VerifyResult withSigningAlgorithm(SigningAlgorithmSpec signingAlgorithmSpec0) {
    }

    public VerifyResult withSigningAlgorithm(String s) {
    }
}

