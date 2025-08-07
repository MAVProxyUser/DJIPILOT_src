package com.amazonaws.services.s3.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CryptoStorageMode extends Enum {
    private static final CryptoStorageMode[] $VALUES;
    public static final enum CryptoStorageMode InstructionFile;
    public static final enum CryptoStorageMode ObjectMetadata;

    static {
        CryptoStorageMode.InstructionFile = new CryptoStorageMode("InstructionFile", 0);
        CryptoStorageMode.ObjectMetadata = new CryptoStorageMode("ObjectMetadata", 1);
        CryptoStorageMode.$VALUES = new CryptoStorageMode[]{CryptoStorageMode.InstructionFile, CryptoStorageMode.ObjectMetadata};
    }

    private CryptoStorageMode(String s, int v) {
    }

    public static CryptoStorageMode valueOf(String s) {
    }

    public static CryptoStorageMode[] values() {
    }
}

