package com.google.zxing.pdf417.encoder;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Compaction extends Enum {
    private static final Compaction[] $VALUES;
    public static final enum Compaction AUTO;
    public static final enum Compaction BYTE;
    public static final enum Compaction NUMERIC;
    public static final enum Compaction TEXT;

    static {
    }

    private Compaction(String s, int v) {
        super(s, v);
    }

    public static Compaction valueOf(String s) {
        return (Compaction)Enum.valueOf(Compaction.class, s);
    }

    public static Compaction[] values() {
        return (Compaction[])Compaction.$VALUES.clone();
    }
}

