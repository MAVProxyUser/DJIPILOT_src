package com.google.protobuf;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NullValue extends Enum implements ProtocolMessageEnum {
    private static final NullValue[] $VALUES;
    public static final enum NullValue NULL_VALUE;
    public static final int NULL_VALUE_VALUE;
    public static final enum NullValue UNRECOGNIZED;
    private static final NullValue[] VALUES;
    private static final EnumLiteMap internalValueMap;
    private final int value;

    static {
    }

    private NullValue(String s, int v, int v1) {
    }

    public static NullValue forNumber(int v) {
    }

    public static final EnumDescriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.ProtocolMessageEnum
    public final EnumDescriptor getDescriptorForType() {
        return NullValue.getDescriptor();
    }

    @Override  // com.google.protobuf.ProtocolMessageEnum
    public final int getNumber() {
        if(this != NullValue.UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
    }

    @Override  // com.google.protobuf.ProtocolMessageEnum
    public final EnumValueDescriptor getValueDescriptor() {
    }

    public static EnumLiteMap internalGetValueMap() {
    }

    public static NullValue valueOf(int v) {
    }

    public static NullValue valueOf(EnumValueDescriptor descriptors$EnumValueDescriptor0) {
    }

    public static NullValue valueOf(String s) {
    }

    public static NullValue[] values() {
    }

    final class com.google.protobuf.NullValue.1 implements EnumLiteMap {
        @Override  // com.google.protobuf.Internal$EnumLiteMap
        public EnumLite findValueByNumber(int v) {
            return this.findValueByNumber(v);
        }

        public NullValue findValueByNumber(int v) {
            return NullValue.forNumber(v);
        }
    }

}

