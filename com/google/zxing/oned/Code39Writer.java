package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public final class Code39Writer extends OneDimensionalCodeWriter {
    @Override  // com.google.zxing.oned.OneDimensionalCodeWriter
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1, Map map0) throws WriterException {
    }

    @Override  // com.google.zxing.oned.OneDimensionalCodeWriter
    public boolean[] encode(String s) {
    }

    private static void toIntArray(int v, int[] arr_v) {
    }

    private static String tryToConvertToExtendedMode(String s) {
    }
}

