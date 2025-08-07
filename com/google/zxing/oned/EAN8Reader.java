package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

public final class EAN8Reader extends UPCEANReader {
    private final int[] decodeMiddleCounters;

    @Override  // com.google.zxing.oned.UPCEANReader
    protected int decodeMiddle(BitArray bitArray0, int[] arr_v, StringBuilder stringBuilder0) throws NotFoundException {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    BarcodeFormat getBarcodeFormat() {
        return BarcodeFormat.EAN_8;
    }
}

