package com.amazonaws.services.kms.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GrantOperation extends Enum {
    private static final GrantOperation[] $VALUES;
    public static final enum GrantOperation CreateGrant;
    public static final enum GrantOperation Decrypt;
    public static final enum GrantOperation DescribeKey;
    public static final enum GrantOperation Encrypt;
    public static final enum GrantOperation GenerateDataKey;
    public static final enum GrantOperation GenerateDataKeyPair;
    public static final enum GrantOperation GenerateDataKeyPairWithoutPlaintext;
    public static final enum GrantOperation GenerateDataKeyWithoutPlaintext;
    public static final enum GrantOperation GetPublicKey;
    public static final enum GrantOperation ReEncryptFrom;
    public static final enum GrantOperation ReEncryptTo;
    public static final enum GrantOperation RetireGrant;
    public static final enum GrantOperation Sign;
    public static final enum GrantOperation Verify;
    private static final Map enumMap;
    private String value;

    static {
    }

    private GrantOperation(String s, int v, String s1) {
    }

    public static GrantOperation fromValue(String s) {
    }

    @Override
    public String toString() {
    }

    public static GrantOperation valueOf(String s) {
    }

    public static GrantOperation[] values() {
    }
}

