package org.msgpack.value;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ValueType extends Enum {
    private static final ValueType[] $VALUES;
    public static final enum ValueType ARRAY;
    public static final enum ValueType BINARY;
    public static final enum ValueType BOOLEAN;
    public static final enum ValueType EXTENSION;
    public static final enum ValueType FLOAT;
    public static final enum ValueType INTEGER;
    public static final enum ValueType MAP;
    public static final enum ValueType NIL;
    public static final enum ValueType STRING;
    private final boolean numberType;
    private final boolean rawType;

    static {
    }

    private ValueType(String s, int v, boolean z, boolean z1) {
        super(s, v);
        this.numberType = z;
        this.rawType = z1;
    }

    public boolean isArrayType() {
    }

    public boolean isBinaryType() {
    }

    public boolean isBooleanType() {
    }

    public boolean isExtensionType() {
        return this == ValueType.EXTENSION;
    }

    public boolean isFloatType() {
    }

    public boolean isIntegerType() {
    }

    public boolean isMapType() {
        return this == ValueType.MAP;
    }

    public boolean isNilType() {
    }

    public boolean isNumberType() {
        return this.numberType;
    }

    public boolean isRawType() {
    }

    public boolean isStringType() {
    }

    public static ValueType valueOf(String s) {
    }

    public static ValueType[] values() {
    }
}

