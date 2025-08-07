package com.amazonaws.internal.config;

public class SignerConfig {
    private final String signerType;

    SignerConfig(SignerConfig signerConfig0) {
        this.signerType = signerConfig0.getSignerType();
    }

    SignerConfig(String s) {
    }

    public String getSignerType() {
    }

    @Override
    public String toString() {
    }
}

