package com.google.zxing.pdf417;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.pdf417.encoder.PDF417;
import java.util.Map;

public final class PDF417Writer implements Writer {
    private static final int DEFAULT_ERROR_CORRECTION_LEVEL;
    private static final int WHITE_SPACE;

    private static BitMatrix bitMatrixFromBitArray(byte[][] arr2_b, int v) {
        BitMatrix bitMatrix0 = new BitMatrix(arr2_b[0].length + v * 2, arr2_b.length + v * 2);
        bitMatrix0.clear();
        int v1 = bitMatrix0.getHeight() - v - 1;
        int v2 = 0;
        while(v2 < arr2_b.length) {
            byte[] arr_b = arr2_b[v2];
            for(int v3 = 0; v3 < arr2_b[0].length; ++v3) {
                if(arr_b[v3] == 1) {
                    bitMatrix0.set(v3 + v, v1);
                }
            }
            ++v2;
            --v1;
        }
        return bitMatrix0;
    }

    private static BitMatrix bitMatrixFromEncoder(PDF417 pDF4170, String s, int v, int v1, int v2, int v3) throws WriterException {
    }

    @Override  // com.google.zxing.Writer
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1) throws WriterException {
    }

    @Override  // com.google.zxing.Writer
    public BitMatrix encode(String s, BarcodeFormat barcodeFormat0, int v, int v1, Map map0) throws WriterException {
    }

    private static byte[][] rotateArray(byte[][] arr2_b) {
    }
}

