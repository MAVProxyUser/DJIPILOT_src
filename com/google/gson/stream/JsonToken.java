package com.google.gson.stream;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class JsonToken extends Enum {
    private static final JsonToken[] $VALUES;
    public static final enum JsonToken BEGIN_ARRAY;
    public static final enum JsonToken BEGIN_OBJECT;
    public static final enum JsonToken BOOLEAN;
    public static final enum JsonToken END_ARRAY;
    public static final enum JsonToken END_DOCUMENT;
    public static final enum JsonToken END_OBJECT;
    public static final enum JsonToken NAME;
    public static final enum JsonToken NULL;
    public static final enum JsonToken NUMBER;
    public static final enum JsonToken STRING;

    static {
    }

    private JsonToken(String s, int v) {
        super(s, v);
    }

    public static JsonToken valueOf(String s) {
    }

    public static JsonToken[] values() {
    }
}

