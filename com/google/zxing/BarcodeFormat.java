package com.google.zxing;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class BarcodeFormat extends Enum {
    private static final BarcodeFormat[] $VALUES;
    public static final enum BarcodeFormat AZTEC;
    public static final enum BarcodeFormat CODABAR;
    public static final enum BarcodeFormat CODE_128;
    public static final enum BarcodeFormat CODE_39;
    public static final enum BarcodeFormat CODE_93;
    public static final enum BarcodeFormat DATA_MATRIX;
    public static final enum BarcodeFormat EAN_13;
    public static final enum BarcodeFormat EAN_8;
    public static final enum BarcodeFormat ITF;
    public static final enum BarcodeFormat MAXICODE;
    public static final enum BarcodeFormat PDF_417;
    public static final enum BarcodeFormat QR_CODE;
    public static final enum BarcodeFormat RSS_14;
    public static final enum BarcodeFormat RSS_EXPANDED;
    public static final enum BarcodeFormat UPC_A;
    public static final enum BarcodeFormat UPC_E;
    public static final enum BarcodeFormat UPC_EAN_EXTENSION;

    static {
    }

    private BarcodeFormat(String s, int v) {
    }

    public static BarcodeFormat valueOf(String s) {
    }

    public static BarcodeFormat[] values() {
    }
}

