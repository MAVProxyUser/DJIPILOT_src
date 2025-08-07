package com.google.zxing.common;

import com.google.zxing.FormatException;
import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CharacterSetECI extends Enum {
    private static final CharacterSetECI[] $VALUES;
    public static final enum CharacterSetECI ASCII;
    public static final enum CharacterSetECI Big5;
    public static final enum CharacterSetECI Cp1250;
    public static final enum CharacterSetECI Cp1251;
    public static final enum CharacterSetECI Cp1252;
    public static final enum CharacterSetECI Cp1256;
    public static final enum CharacterSetECI Cp437;
    public static final enum CharacterSetECI EUC_KR;
    public static final enum CharacterSetECI GB18030;
    public static final enum CharacterSetECI ISO8859_1;
    public static final enum CharacterSetECI ISO8859_10;
    public static final enum CharacterSetECI ISO8859_11;
    public static final enum CharacterSetECI ISO8859_13;
    public static final enum CharacterSetECI ISO8859_14;
    public static final enum CharacterSetECI ISO8859_15;
    public static final enum CharacterSetECI ISO8859_16;
    public static final enum CharacterSetECI ISO8859_2;
    public static final enum CharacterSetECI ISO8859_3;
    public static final enum CharacterSetECI ISO8859_4;
    public static final enum CharacterSetECI ISO8859_5;
    public static final enum CharacterSetECI ISO8859_6;
    public static final enum CharacterSetECI ISO8859_7;
    public static final enum CharacterSetECI ISO8859_8;
    public static final enum CharacterSetECI ISO8859_9;
    private static final Map NAME_TO_ECI;
    public static final enum CharacterSetECI SJIS;
    public static final enum CharacterSetECI UTF8;
    public static final enum CharacterSetECI UnicodeBigUnmarked;
    private static final Map VALUE_TO_ECI;
    private final String[] otherEncodingNames;
    private final int[] values;

    static {
    }

    private CharacterSetECI(String s, int v, int v1) {
    }

    private CharacterSetECI(String s, int v, int v1, String[] arr_s) {
    }

    private CharacterSetECI(String s, int v, int[] arr_v, String[] arr_s) {
    }

    public static CharacterSetECI getCharacterSetECIByName(String s) {
    }

    public static CharacterSetECI getCharacterSetECIByValue(int v) throws FormatException {
    }

    public int getValue() {
    }

    public static CharacterSetECI valueOf(String s) {
    }

    public static CharacterSetECI[] values() {
    }
}

