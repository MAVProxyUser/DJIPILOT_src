package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public abstract class OneDimensionalCodeWriter implements Writer {
    protected static int appendPattern(boolean[] arr_z, int v, int[] arr_v, boolean z) {
    }

    @Override  // com.google.zxing.Writer
    public final BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1) throws WriterException {
    }

    @Override  // com.google.zxing.Writer
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1, Map map0) throws WriterException {
    }

    public abstract boolean[] encode(String arg1);

    public int getDefaultMargin() {
    }

    private static BitMatrix renderResult(boolean[] arr_z, int v, int v1, int v2) {
    }
}

