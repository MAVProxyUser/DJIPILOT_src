package com.drew.imaging.png;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PngColorType extends Enum {
    public static final enum PngColorType Greyscale;
    public static final enum PngColorType GreyscaleWithAlpha;
    public static final enum PngColorType IndexedColor;
    public static final enum PngColorType TrueColor;
    public static final enum PngColorType TrueColorWithAlpha;
    private final int[] _allowedBitDepths;
    private final String _description;
    private final int _numericValue;
    private static final PngColorType[] hpH;

    static {
    }

    private PngColorType(String s, int v, int v1, String s1, int[] arr_v) {
    }

    public static PngColorType fromNumericValue(int v) {
    }

    public int[] getAllowedBitDepths() {
    }

    public String getDescription() {
    }

    public int getNumericValue() {
    }

    public static PngColorType valueOf(String s) {
        return (PngColorType)Enum.valueOf(PngColorType.class, s);
    }

    public static PngColorType[] values() {
    }
}

