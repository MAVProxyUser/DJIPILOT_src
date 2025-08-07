package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public final class UPCAWriter implements Writer {
    private final EAN13Writer subWriter;

    @Override  // com.google.zxing.Writer
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1) throws WriterException {
    }

    @Override  // com.google.zxing.Writer
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1, Map map0) throws WriterException {
        if(barcodeFormat0 == BarcodeFormat.UPC_A) {
            return this.subWriter.encode("0" + s, BarcodeFormat.EAN_13, v, v1, map0);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got " + barcodeFormat0);
    }
}

