package com.google.zxing.aztec;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Writer;
import com.google.zxing.aztec.encoder.AztecCode;
import com.google.zxing.common.BitMatrix;
import java.nio.charset.Charset;
import java.util.Map;

public final class AztecWriter implements Writer {
    private static BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1, Charset charset0, int v2, int v3) {
    }

    @Override  // com.google.zxing.Writer
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1) {
    }

    @Override  // com.google.zxing.Writer
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1, Map map0) {
    }

    private static BitMatrix renderResult(AztecCode aztecCode0, int v, int v1) {
    }
}

