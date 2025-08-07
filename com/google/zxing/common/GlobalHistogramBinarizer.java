package com.google.zxing.common;

import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;

public class GlobalHistogramBinarizer extends Binarizer {
    private static final byte[] EMPTY;
    private static final int LUMINANCE_BITS;
    private static final int LUMINANCE_BUCKETS;
    private static final int LUMINANCE_SHIFT;
    private final int[] buckets;
    private byte[] luminances;

    static {
        GlobalHistogramBinarizer.EMPTY = new byte[0];
    }

    public GlobalHistogramBinarizer(LuminanceSource luminanceSource0) {
    }

    @Override  // com.google.zxing.Binarizer
    public Binarizer createBinarizer(LuminanceSource luminanceSource0) {
    }

    private static int estimateBlackPoint(int[] arr_v) throws NotFoundException {
    }

    @Override  // com.google.zxing.Binarizer
    public BitMatrix getBlackMatrix() throws NotFoundException {
    }

    @Override  // com.google.zxing.Binarizer
    public BitArray getBlackRow(int v, BitArray bitArray0) throws NotFoundException {
    }

    private void initArrays(int v) {
    }
}

