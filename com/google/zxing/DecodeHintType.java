package com.google.zxing;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DecodeHintType extends Enum {
    private static final DecodeHintType[] $VALUES;
    public static final enum DecodeHintType ALLOWED_EAN_EXTENSIONS;
    public static final enum DecodeHintType ALLOWED_LENGTHS;
    public static final enum DecodeHintType ASSUME_CODE_39_CHECK_DIGIT;
    public static final enum DecodeHintType ASSUME_GS1;
    public static final enum DecodeHintType CHARACTER_SET;
    public static final enum DecodeHintType NEED_RESULT_POINT_CALLBACK;
    public static final enum DecodeHintType OTHER;
    public static final enum DecodeHintType POSSIBLE_FORMATS;
    public static final enum DecodeHintType PURE_BARCODE;
    public static final enum DecodeHintType RETURN_CODABAR_START_END;
    public static final enum DecodeHintType TRY_HARDER;
    private final Class valueType;

    static {
    }

    private DecodeHintType(String s, int v, Class class0) {
    }

    public Class getValueType() {
        return this.valueType;
    }

    public static DecodeHintType valueOf(String s) {
    }

    public static DecodeHintType[] values() {
    }
}

