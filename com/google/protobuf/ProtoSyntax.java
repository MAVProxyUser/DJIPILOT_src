package com.google.protobuf;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ProtoSyntax extends Enum {
    private static final ProtoSyntax[] $VALUES;
    public static final enum ProtoSyntax PROTO2;
    public static final enum ProtoSyntax PROTO3;

    static {
    }

    private ProtoSyntax(String s, int v) {
    }

    public static ProtoSyntax valueOf(String s) {
        return (ProtoSyntax)Enum.valueOf(ProtoSyntax.class, s);
    }

    public static ProtoSyntax[] values() {
    }
}

