package com.amazonaws.services.s3.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CryptoMode extends Enum {
    private static final CryptoMode[] $VALUES;
    public static final enum CryptoMode AuthenticatedEncryption;
    public static final enum CryptoMode EncryptionOnly;
    public static final enum CryptoMode StrictAuthenticatedEncryption;

    static {
    }

    private CryptoMode(String s, int v) {
        super(s, v);
    }

    public static CryptoMode valueOf(String s) {
    }

    public static CryptoMode[] values() {
    }
}

