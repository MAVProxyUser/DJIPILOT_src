package com.google.zxing.qrcode.decoder;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Mode extends Enum {
    private static final Mode[] $VALUES;
    public static final enum Mode ALPHANUMERIC;
    public static final enum Mode BYTE;
    public static final enum Mode ECI;
    public static final enum Mode FNC1_FIRST_POSITION;
    public static final enum Mode FNC1_SECOND_POSITION;
    public static final enum Mode HANZI;
    public static final enum Mode KANJI;
    public static final enum Mode NUMERIC;
    public static final enum Mode STRUCTURED_APPEND;
    public static final enum Mode TERMINATOR;
    private final int bits;
    private final int[] characterCountBitsForVersions;

    static {
    }

    private Mode(String s, int v, int[] arr_v, int v1) {
        super(s, v);
        this.characterCountBitsForVersions = arr_v;
        this.bits = v1;
    }

    public static Mode forBits(int v) {
    }

    public int getBits() {
    }

    public int getCharacterCountBits(Version version0) {
    }

    public static Mode valueOf(String s) {
        return (Mode)Enum.valueOf(Mode.class, s);
    }

    public static Mode[] values() {
    }
}

