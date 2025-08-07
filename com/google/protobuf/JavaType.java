package com.google.protobuf;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class JavaType extends Enum {
    private static final JavaType[] $VALUES;
    public static final enum JavaType BOOLEAN;
    public static final enum JavaType BYTE_STRING;
    public static final enum JavaType DOUBLE;
    public static final enum JavaType ENUM;
    public static final enum JavaType FLOAT;
    public static final enum JavaType INT;
    public static final enum JavaType LONG;
    public static final enum JavaType MESSAGE;
    public static final enum JavaType STRING;
    public static final enum JavaType VOID;
    private final Class boxedType;
    private final Object defaultDefault;
    private final Class type;

    static {
    }

    private JavaType(String s, int v, Class class0, Class class1, Object object0) {
        super(s, v);
        this.type = class0;
        this.boxedType = class1;
        this.defaultDefault = object0;
    }

    public Class getBoxedType() {
    }

    public Object getDefaultDefault() {
    }

    public Class getType() {
    }

    public boolean isValidType(Class class0) {
    }

    public static JavaType valueOf(String s) {
    }

    public static JavaType[] values() {
    }
}

