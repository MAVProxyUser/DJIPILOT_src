package com.google.zxing;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ResultMetadataType extends Enum {
    private static final ResultMetadataType[] $VALUES;
    public static final enum ResultMetadataType BYTE_SEGMENTS;
    public static final enum ResultMetadataType ERROR_CORRECTION_LEVEL;
    public static final enum ResultMetadataType ISSUE_NUMBER;
    public static final enum ResultMetadataType ORIENTATION;
    public static final enum ResultMetadataType OTHER;
    public static final enum ResultMetadataType PDF417_EXTRA_METADATA;
    public static final enum ResultMetadataType POSSIBLE_COUNTRY;
    public static final enum ResultMetadataType STRUCTURED_APPEND_PARITY;
    public static final enum ResultMetadataType STRUCTURED_APPEND_SEQUENCE;
    public static final enum ResultMetadataType SUGGESTED_PRICE;
    public static final enum ResultMetadataType UPC_EAN_EXTENSION;

    static {
    }

    private ResultMetadataType(String s, int v) {
    }

    public static ResultMetadataType valueOf(String s) {
    }

    public static ResultMetadataType[] values() {
    }
}

