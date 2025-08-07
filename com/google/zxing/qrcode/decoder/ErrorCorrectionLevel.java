package com.google.zxing.qrcode.decoder;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ErrorCorrectionLevel extends Enum {
    private static final ErrorCorrectionLevel[] $VALUES;
    private static final ErrorCorrectionLevel[] FOR_BITS;
    public static final enum ErrorCorrectionLevel H;
    public static final enum ErrorCorrectionLevel L;
    public static final enum ErrorCorrectionLevel M;
    public static final enum ErrorCorrectionLevel Q;
    private final int bits;

    static {
        ErrorCorrectionLevel.L = new ErrorCorrectionLevel("L", 0, 1);
        ErrorCorrectionLevel.M = new ErrorCorrectionLevel("M", 1, 0);
        ErrorCorrectionLevel.Q = new ErrorCorrectionLevel("Q", 2, 3);
        ErrorCorrectionLevel.H = new ErrorCorrectionLevel("H", 3, 2);
        ErrorCorrectionLevel.$VALUES = new ErrorCorrectionLevel[]{ErrorCorrectionLevel.L, ErrorCorrectionLevel.M, ErrorCorrectionLevel.Q, ErrorCorrectionLevel.H};
        ErrorCorrectionLevel.FOR_BITS = new ErrorCorrectionLevel[]{ErrorCorrectionLevel.M, ErrorCorrectionLevel.L, ErrorCorrectionLevel.H, ErrorCorrectionLevel.Q};
    }

    private ErrorCorrectionLevel(String s, int v, int v1) {
    }

    public static ErrorCorrectionLevel forBits(int v) {
    }

    public int getBits() {
    }

    public static ErrorCorrectionLevel valueOf(String s) {
    }

    public static ErrorCorrectionLevel[] values() {
    }
}

