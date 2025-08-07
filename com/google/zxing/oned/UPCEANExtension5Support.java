package com.google.zxing.oned;

import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Map;

final class UPCEANExtension5Support {
    private static final int[] CHECK_DIGIT_ENCODINGS;
    private final int[] decodeMiddleCounters;
    private final StringBuilder decodeRowStringBuffer;

    static {
    }

    private int decodeMiddle(BitArray bitArray0, int[] arr_v, StringBuilder stringBuilder0) throws NotFoundException {
    }

    Result decodeRow(int v, BitArray bitArray0, int[] arr_v) throws NotFoundException {
    }

    private static int determineCheckDigit(int v) throws NotFoundException {
    }

    private static int extensionChecksum(CharSequence charSequence0) {
        int v = charSequence0.length();
        int v1 = v - 2;
        int v2 = 0;
        while(v1 >= 0) {
            v2 += charSequence0.charAt(v1) - 0x30;
            v1 += -2;
        }
        int v3 = v2 * 3;
        for(int v4 = v - 1; v4 >= 0; v4 += -2) {
            v3 += charSequence0.charAt(v4) - 0x30;
        }
        return v3 * 3 % 10;
    }

    private static String parseExtension5String(String s) {
    }

    private static Map parseExtensionString(String s) {
    }
}

