package com.amazonaws.services.kms.model;

import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CustomerMasterKeySpec extends Enum {
    private static final CustomerMasterKeySpec[] $VALUES;
    public static final enum CustomerMasterKeySpec ECC_NIST_P256;
    public static final enum CustomerMasterKeySpec ECC_NIST_P384;
    public static final enum CustomerMasterKeySpec ECC_NIST_P521;
    public static final enum CustomerMasterKeySpec ECC_SECG_P256K1;
    public static final enum CustomerMasterKeySpec RSA_2048;
    public static final enum CustomerMasterKeySpec RSA_3072;
    public static final enum CustomerMasterKeySpec RSA_4096;
    public static final enum CustomerMasterKeySpec SYMMETRIC_DEFAULT;
    private static final Map enumMap;
    private String value;

    static {
    }

    private CustomerMasterKeySpec(String s, int v, String s1) {
        super(s, v);
        this.value = s1;
    }

    public static CustomerMasterKeySpec fromValue(String s) {
    }

    @Override
    public String toString() {
        return this.value;
    }

    public static CustomerMasterKeySpec valueOf(String s) {
        return (CustomerMasterKeySpec)Enum.valueOf(CustomerMasterKeySpec.class, s);
    }

    public static CustomerMasterKeySpec[] values() {
    }
}

