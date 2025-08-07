package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.common.BitArray;

abstract class AI01weightDecoder extends AI01decoder {
    AI01weightDecoder(BitArray bitArray0) {
        super(bitArray0);
    }

    protected abstract void addWeightCode(StringBuilder arg1, int arg2);

    protected abstract int checkWeight(int arg1);

    final void encodeCompressedWeight(StringBuilder stringBuilder0, int v, int v1) {
        int v2 = this.getGeneralDecoder().extractNumericValueFromBitArray(v, v1);
        this.addWeightCode(stringBuilder0, v2);
        int v3 = this.checkWeight(v2);
        int v4 = 100000;
        for(int v5 = 0; v5 < 5; ++v5) {
            if(v3 / v4 == 0) {
                stringBuilder0.append('0');
            }
            v4 /= 10;
        }
        stringBuilder0.append(v3);
    }
}

