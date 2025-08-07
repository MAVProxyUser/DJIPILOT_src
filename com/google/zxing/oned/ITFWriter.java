package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public final class ITFWriter extends OneDimensionalCodeWriter {
    private static final int[] END_PATTERN;
    private static final int[] START_PATTERN;

    static {
    }

    @Override  // com.google.zxing.oned.OneDimensionalCodeWriter
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1, Map map0) throws WriterException {
    }

    @Override  // com.google.zxing.oned.OneDimensionalCodeWriter
    public boolean[] encode(String s) {
    }
}

