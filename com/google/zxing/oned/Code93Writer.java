package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public class Code93Writer extends OneDimensionalCodeWriter {
    private static int appendPattern(boolean[] arr_z, int v, int[] arr_v) {
    }

    @Override  // com.google.zxing.oned.OneDimensionalCodeWriter
    @Deprecated
    protected static int appendPattern(boolean[] arr_z, int v, int[] arr_v, boolean z) {
        return Code93Writer.appendPattern(arr_z, v, arr_v);
    }

    private static int computeChecksumIndex(String s, int v) {
        int v1 = s.length() - 1;
        int v2 = 0;
        int v3 = 1;
        while(v1 >= 0) {
            v2 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(s.charAt(v1)) * v3;
            ++v3;
            v3 = v3 <= v ? v3 + 1 : 1;
            --v1;
        }
        return v2 % 0x2F;
    }

    @Override  // com.google.zxing.oned.OneDimensionalCodeWriter
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1, Map map0) throws WriterException {
    }

    @Override  // com.google.zxing.oned.OneDimensionalCodeWriter
    public boolean[] encode(String s) {
    }

    private static void toIntArray(int v, int[] arr_v) {
    }
}

