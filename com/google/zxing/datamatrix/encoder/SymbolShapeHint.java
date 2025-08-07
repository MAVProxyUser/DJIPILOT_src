package com.google.zxing.datamatrix.encoder;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SymbolShapeHint extends Enum {
    private static final SymbolShapeHint[] $VALUES;
    public static final enum SymbolShapeHint FORCE_NONE;
    public static final enum SymbolShapeHint FORCE_RECTANGLE;
    public static final enum SymbolShapeHint FORCE_SQUARE;

    static {
    }

    private SymbolShapeHint(String s, int v) {
        super(s, v);
    }

    public static SymbolShapeHint valueOf(String s) {
    }

    public static SymbolShapeHint[] values() {
        return (SymbolShapeHint[])SymbolShapeHint.$VALUES.clone();
    }
}

