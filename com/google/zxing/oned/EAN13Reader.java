package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

public final class EAN13Reader extends UPCEANReader {
    static final int[] FIRST_DIGIT_ENCODINGS;
    private final int[] decodeMiddleCounters;

    static {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    protected int decodeMiddle(BitArray bitArray0, int[] arr_v, StringBuilder stringBuilder0) throws NotFoundException {
    }

    private static void determineFirstDigit(StringBuilder stringBuilder0, int v) throws NotFoundException {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    BarcodeFormat getBarcodeFormat() {
        return BarcodeFormat.EAN_13;
    }
}

