package com.google.zxing.datamatrix.encoder;

import com.google.zxing.Dimension;
import java.util.Arrays;

public final class HighLevelEncoder {
    static final int ASCII_ENCODATION;
    static final int BASE256_ENCODATION;
    static final int C40_ENCODATION;
    static final char C40_UNLATCH;
    static final int EDIFACT_ENCODATION;
    static final char LATCH_TO_ANSIX12;
    static final char LATCH_TO_BASE256;
    static final char LATCH_TO_C40;
    static final char LATCH_TO_EDIFACT;
    static final char LATCH_TO_TEXT;
    private static final char MACRO_05;
    private static final String MACRO_05_HEADER;
    private static final char MACRO_06;
    private static final String MACRO_06_HEADER;
    private static final String MACRO_TRAILER;
    private static final char PAD;
    static final int TEXT_ENCODATION;
    static final char UPPER_SHIFT;
    static final int X12_ENCODATION;
    static final char X12_UNLATCH;

    public static int determineConsecutiveDigitCount(CharSequence charSequence0, int v) {
    }

    public static String encodeHighLevel(String s) {
    }

    public static String encodeHighLevel(String s, SymbolShapeHint symbolShapeHint0, Dimension dimension0, Dimension dimension1) {
    }

    private static int findMinimums(float[] arr_f, int[] arr_v, int v, byte[] arr_b) {
        Arrays.fill(arr_b, 0);
        int v1 = v;
        for(int v2 = 0; v2 < 6; ++v2) {
            arr_v[v2] = (int)Math.ceil(arr_f[v2]);
            int v3 = arr_v[v2];
            if(v1 > v3) {
                Arrays.fill(arr_b, 0);
                v1 = v3;
            }
            if(v1 == v3) {
                arr_b[v2] = (byte)(arr_b[v2] + 1);
            }
        }
        return v1;
    }

    private static int getMinimumCount(byte[] arr_b) {
    }

    static void illegalCharacter(char c) {
    }

    static boolean isDigit(char c) {
    }

    static boolean isExtendedASCII(char c) {
    }

    private static boolean isNativeC40(char c) {
    }

    private static boolean isNativeEDIFACT(char c) {
    }

    private static boolean isNativeText(char c) {
        return c == 0x20 || c >= 0x30 && c <= 57 || c >= 97 && c <= 0x7A;
    }

    private static boolean isNativeX12(char c) {
    }

    private static boolean isSpecialB256(char c) {
    }

    private static boolean isX12TermSep(char c) {
    }

    static int lookAheadTest(CharSequence charSequence0, int v, int v1) {
        float[] arr_f;
        if(v >= charSequence0.length()) {
            return v1;
        }
        if(v1 == 0) {
            arr_f = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        }
        else {
            arr_f = new float[]{1.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.25f};
            arr_f[v1] = 0.0f;
        }
        int v2 = 0;
        do {
        label_8:
            int v3 = v + v2;
            if(v3 == charSequence0.length()) {
                byte[] arr_b = new byte[6];
                int[] arr_v = new int[6];
                int v4 = HighLevelEncoder.findMinimums(arr_f, arr_v, 0x7FFFFFFF, arr_b);
                int v5 = HighLevelEncoder.getMinimumCount(arr_b);
                if(arr_v[0] == v4) {
                    return 0;
                }
                if(v5 == 1 && arr_b[5] > 0) {
                    return 5;
                }
                if(v5 == 1 && arr_b[4] > 0) {
                    return 4;
                }
                if(v5 == 1 && arr_b[2] > 0) {
                    return 2;
                }
                return v5 != 1 || arr_b[3] <= 0 ? 1 : 3;
            }
            int v6 = charSequence0.charAt(v3);
            ++v2;
            if(HighLevelEncoder.isDigit(((char)v6))) {
                arr_f[0] += 0.5f;
            }
            else if(HighLevelEncoder.isExtendedASCII(((char)v6))) {
                arr_f[0] = (float)Math.ceil(arr_f[0]);
                arr_f[0] += 2.0f;
            }
            else {
                arr_f[0] = (float)Math.ceil(arr_f[0]);
                ++arr_f[0];
            }
            if(HighLevelEncoder.isNativeC40(((char)v6))) {
                arr_f[1] += 0.666667f;
            }
            else if(HighLevelEncoder.isExtendedASCII(((char)v6))) {
                arr_f[1] += 2.666667f;
            }
            else {
                arr_f[1] += 1.333333f;
            }
            if(HighLevelEncoder.isNativeText(((char)v6))) {
                arr_f[2] += 0.666667f;
            }
            else if(HighLevelEncoder.isExtendedASCII(((char)v6))) {
                arr_f[2] += 2.666667f;
            }
            else {
                arr_f[2] += 1.333333f;
            }
            if(HighLevelEncoder.isNativeX12(((char)v6))) {
                arr_f[3] += 0.666667f;
            }
            else if(HighLevelEncoder.isExtendedASCII(((char)v6))) {
                arr_f[3] += 4.333333f;
            }
            else {
                arr_f[3] += 3.333333f;
            }
            if(HighLevelEncoder.isNativeEDIFACT(((char)v6))) {
                arr_f[4] += 0.75f;
            }
            else if(HighLevelEncoder.isExtendedASCII(((char)v6))) {
                arr_f[4] += 4.25f;
            }
            else {
                arr_f[4] += 3.25f;
            }
            ++arr_f[5];
            if(v2 < 4) {
                goto label_8;
            }
            int[] arr_v1 = new int[6];
            byte[] arr_b1 = new byte[6];
            HighLevelEncoder.findMinimums(arr_f, arr_v1, 0x7FFFFFFF, arr_b1);
            int v7 = HighLevelEncoder.getMinimumCount(arr_b1);
            if(arr_v1[0] < arr_v1[5] && arr_v1[0] < arr_v1[1] && arr_v1[0] < arr_v1[2] && arr_v1[0] < arr_v1[3] && arr_v1[0] < arr_v1[4]) {
                return 0;
            }
            if(arr_v1[5] < arr_v1[0] || arr_b1[1] + arr_b1[2] + arr_b1[3] + arr_b1[4] == 0) {
                return 5;
            }
            if(v7 == 1 && arr_b1[4] > 0) {
                return 4;
            }
            if(v7 == 1 && arr_b1[2] > 0) {
                return 2;
            }
            if(v7 == 1 && arr_b1[3] > 0) {
                return 3;
            }
            if(arr_v1[1] + 1 >= arr_v1[0] || arr_v1[1] + 1 >= arr_v1[5] || arr_v1[1] + 1 >= arr_v1[4] || arr_v1[1] + 1 >= arr_v1[2]) {
                goto label_8;
            }
            if(arr_v1[1] < arr_v1[3]) {
                return 1;
            }
        }
        while(arr_v1[1] != arr_v1[3]);
        for(int v8 = v + v2 + 1; v8 < charSequence0.length(); ++v8) {
            int v9 = charSequence0.charAt(v8);
            if(HighLevelEncoder.isX12TermSep(((char)v9))) {
                return 3;
            }
            if(!HighLevelEncoder.isNativeX12(((char)v9))) {
                return 1;
            }
        }
        return 1;
    }

    private static char randomize253State(char c, int v) {
        int v1 = c + (v * 0x95 % 0xFD + 1);
        return (char)(v1 <= 0xFE ? c + (v * 0x95 % 0xFD + 1) : v1 - 0xFE);
    }
}

