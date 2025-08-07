package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

public final class UPCEReader extends UPCEANReader {
    private static final int[] MIDDLE_END_PATTERN;
    static final int[][] NUMSYS_AND_CHECK_DIGIT_PATTERNS;
    private final int[] decodeMiddleCounters;

    static {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    protected boolean checkChecksum(String s) throws FormatException {
    }

    public static String convertUPCEtoUPCA(String s) {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    protected int[] decodeEnd(BitArray bitArray0, int v) throws NotFoundException {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    protected int decodeMiddle(BitArray bitArray0, int[] arr_v, StringBuilder stringBuilder0) throws NotFoundException {
        int[] arr_v1 = this.decodeMiddleCounters;
        arr_v1[0] = 0;
        arr_v1[1] = 0;
        arr_v1[2] = 0;
        arr_v1[3] = 0;
        int v = bitArray0.getSize();
        int v1 = arr_v[1];
        int v2 = 0;
        int v3 = 0;
        while(v2 < 6 && v1 < v) {
            int v4 = UPCEReader.decodeDigit(bitArray0, arr_v1, v1, UPCEReader.L_AND_G_PATTERNS);
            stringBuilder0.append(((char)(v4 % 10 + 0x30)));
            int v5 = v1;
            for(int v6 = 0; v6 < arr_v1.length; ++v6) {
                v5 += arr_v1[v6];
            }
            if(v4 >= 10) {
                v3 |= 1 << 5 - v2;
            }
            ++v2;
            v1 = v5;
        }
        UPCEReader.determineNumSysAndCheckDigit(stringBuilder0, v3);
        return v1;
    }

    private static void determineNumSysAndCheckDigit(StringBuilder stringBuilder0, int v) throws NotFoundException {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    BarcodeFormat getBarcodeFormat() {
    }
}

