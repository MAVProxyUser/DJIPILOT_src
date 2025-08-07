package com.amazonaws.util.json;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AwsJsonToken extends Enum {
    private static final AwsJsonToken[] $VALUES;
    public static final enum AwsJsonToken BEGIN_ARRAY;
    public static final enum AwsJsonToken BEGIN_OBJECT;
    public static final enum AwsJsonToken END_ARRAY;
    public static final enum AwsJsonToken END_OBJECT;
    public static final enum AwsJsonToken FIELD_NAME;
    public static final enum AwsJsonToken UNKNOWN;
    public static final enum AwsJsonToken VALUE_BOOLEAN;
    public static final enum AwsJsonToken VALUE_NULL;
    public static final enum AwsJsonToken VALUE_NUMBER;
    public static final enum AwsJsonToken VALUE_STRING;

    static {
        AwsJsonToken.BEGIN_ARRAY = new AwsJsonToken("BEGIN_ARRAY", 0);
        AwsJsonToken.END_ARRAY = new AwsJsonToken("END_ARRAY", 1);
        AwsJsonToken.BEGIN_OBJECT = new AwsJsonToken("BEGIN_OBJECT", 2);
        AwsJsonToken.END_OBJECT = new AwsJsonToken("END_OBJECT", 3);
        AwsJsonToken.FIELD_NAME = new AwsJsonToken("FIELD_NAME", 4);
        AwsJsonToken.VALUE_BOOLEAN = new AwsJsonToken("VALUE_BOOLEAN", 5);
        AwsJsonToken.VALUE_NULL = new AwsJsonToken("VALUE_NULL", 6);
        AwsJsonToken.VALUE_NUMBER = new AwsJsonToken("VALUE_NUMBER", 7);
        AwsJsonToken.VALUE_STRING = new AwsJsonToken("VALUE_STRING", 8);
        AwsJsonToken.UNKNOWN = new AwsJsonToken("UNKNOWN", 9);
        AwsJsonToken.$VALUES = new AwsJsonToken[]{AwsJsonToken.BEGIN_ARRAY, AwsJsonToken.END_ARRAY, AwsJsonToken.BEGIN_OBJECT, AwsJsonToken.END_OBJECT, AwsJsonToken.FIELD_NAME, AwsJsonToken.VALUE_BOOLEAN, AwsJsonToken.VALUE_NULL, AwsJsonToken.VALUE_NUMBER, AwsJsonToken.VALUE_STRING, AwsJsonToken.UNKNOWN};
    }

    private AwsJsonToken(String s, int v) {
    }

    public static AwsJsonToken valueOf(String s) {
        return (AwsJsonToken)Enum.valueOf(AwsJsonToken.class, s);
    }

    public static AwsJsonToken[] values() {
    }
}

