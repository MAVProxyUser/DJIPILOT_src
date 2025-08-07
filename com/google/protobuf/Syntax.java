package com.google.protobuf;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Syntax extends Enum implements ProtocolMessageEnum {
    private static final Syntax[] $VALUES;
    public static final enum Syntax SYNTAX_PROTO2;
    public static final int SYNTAX_PROTO2_VALUE;
    public static final enum Syntax SYNTAX_PROTO3;
    public static final int SYNTAX_PROTO3_VALUE;
    public static final enum Syntax UNRECOGNIZED;
    private static final Syntax[] VALUES;
    private static final EnumLiteMap internalValueMap;
    private final int value;

    static {
        Syntax.SYNTAX_PROTO2 = new Syntax("SYNTAX_PROTO2", 0, 0);
        Syntax.SYNTAX_PROTO3 = new Syntax("SYNTAX_PROTO3", 1, 1);
        Syntax.UNRECOGNIZED = new Syntax("UNRECOGNIZED", 2, -1);
        Syntax.$VALUES = new Syntax[]{Syntax.SYNTAX_PROTO2, Syntax.SYNTAX_PROTO3, Syntax.UNRECOGNIZED};
        Syntax.internalValueMap = new EnumLiteMap() {
            @Override  // com.google.protobuf.Internal$EnumLiteMap
            public EnumLite findValueByNumber(int v) {
                return this.findValueByNumber(v);
            }

            public Syntax findValueByNumber(int v) {
                return Syntax.forNumber(v);
            }
        };
        Syntax.VALUES = Syntax.values();
    }

    private Syntax(String s, int v, int v1) {
    }

    public static Syntax forNumber(int v) {
    }

    public static final EnumDescriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.ProtocolMessageEnum
    public final EnumDescriptor getDescriptorForType() {
    }

    @Override  // com.google.protobuf.ProtocolMessageEnum
    public final int getNumber() {
    }

    @Override  // com.google.protobuf.ProtocolMessageEnum
    public final EnumValueDescriptor getValueDescriptor() {
    }

    public static EnumLiteMap internalGetValueMap() {
    }

    public static Syntax valueOf(int v) {
    }

    public static Syntax valueOf(EnumValueDescriptor descriptors$EnumValueDescriptor0) {
    }

    public static Syntax valueOf(String s) {
    }

    public static Syntax[] values() {
    }
}

