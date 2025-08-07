package org.objectweb.asm.tree.analysis;

import org.objectweb.asm.Type;

public class BasicValue implements Value {
    public static final BasicValue DOUBLE_VALUE;
    public static final BasicValue FLOAT_VALUE;
    public static final BasicValue INT_VALUE;
    public static final BasicValue LONG_VALUE;
    public static final BasicValue REFERENCE_VALUE;
    public static final BasicValue RETURNADDRESS_VALUE;
    public static final BasicValue UNINITIALIZED_VALUE;
    private final Type type;

    static {
    }

    public BasicValue(Type type0) {
        this.type = type0;
    }

    static void _clinit_() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.Value
    public int getSize() {
    }

    public Type getType() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isReference() {
    }

    @Override
    public String toString() {
    }
}

