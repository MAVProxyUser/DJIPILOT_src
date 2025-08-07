package com.google.zxing;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EncodeHintType extends Enum {
    private static final EncodeHintType[] $VALUES;
    public static final enum EncodeHintType AZTEC_LAYERS;
    public static final enum EncodeHintType CHARACTER_SET;
    public static final enum EncodeHintType DATA_MATRIX_SHAPE;
    public static final enum EncodeHintType ERROR_CORRECTION;
    public static final enum EncodeHintType MARGIN;
    public static final enum EncodeHintType MAX_SIZE;
    public static final enum EncodeHintType MIN_SIZE;
    public static final enum EncodeHintType PDF417_COMPACT;
    public static final enum EncodeHintType PDF417_COMPACTION;
    public static final enum EncodeHintType PDF417_DIMENSIONS;
    public static final enum EncodeHintType QR_VERSION;

    static {
    }

    private EncodeHintType(String s, int v) {
    }

    public static EncodeHintType valueOf(String s) {
    }

    public static EncodeHintType[] values() {
        return (EncodeHintType[])EncodeHintType.$VALUES.clone();
    }
}

