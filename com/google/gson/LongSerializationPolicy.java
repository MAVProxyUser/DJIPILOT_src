package com.google.gson;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public abstract class LongSerializationPolicy extends Enum {
    private static final LongSerializationPolicy[] $VALUES;
    public static final enum LongSerializationPolicy DEFAULT;
    public static final enum LongSerializationPolicy STRING;

    static {
    }

    private LongSerializationPolicy(String s, int v) {
    }

    LongSerializationPolicy(String s, int v, com.google.gson.LongSerializationPolicy.1 longSerializationPolicy$10) {
    }

    public abstract JsonElement serialize(Long arg1);

    public static LongSerializationPolicy valueOf(String s) {
    }

    public static LongSerializationPolicy[] values() {
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.gson.LongSerializationPolicy.1 extends LongSerializationPolicy {
        com.google.gson.LongSerializationPolicy.1(String s, int v) {
            super(s, v, null);
        }

        @Override  // com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long long0) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.google.gson.LongSerializationPolicy.2 extends LongSerializationPolicy {
        com.google.gson.LongSerializationPolicy.2(String s, int v) {
        }

        @Override  // com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long long0) {
        }
    }

}

