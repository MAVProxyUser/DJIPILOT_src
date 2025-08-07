package com.squareup.wire;

import java.io.IOException;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FieldEncoding extends Enum {
    public static final enum FieldEncoding FIXED32;
    public static final enum FieldEncoding FIXED64;
    public static final enum FieldEncoding LENGTH_DELIMITED;
    public static final enum FieldEncoding VARINT;
    private static final FieldEncoding[] izY;
    final int value;

    static {
    }

    private FieldEncoding(String s, int v, int v1) {
    }

    static FieldEncoding CX(int v) throws IOException {
    }

    public ProtoAdapter rawProtoAdapter() {
    }

    public static FieldEncoding valueOf(String s) {
    }

    public static FieldEncoding[] values() {
    }

    class com.squareup.wire.FieldEncoding.1 {
        static final int[] izZ;

        static {
        }
    }

}

