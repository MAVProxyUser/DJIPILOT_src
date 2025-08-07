package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.common.BitArray;

abstract class AI01decoder extends AbstractExpandedDecoder {
    static final int GTIN_SIZE;

    AI01decoder(BitArray bitArray0) {
    }

    private static void appendCheckDigit(StringBuilder stringBuilder0, int v) {
        int v1 = 0;
        int v2 = 0;
        for(int v3 = 0; v3 < 13; ++v3) {
            int v4 = stringBuilder0.charAt(v3 + v) - 0x30;
            if((v3 & 1) == 0) {
                v4 *= 3;
            }
            v2 += v4;
        }
        int v5 = 10 - v2 % 10;
        if(v5 != 10) {
            v1 = v5;
        }
        stringBuilder0.append(v1);
    }

    final void encodeCompressedGtin(StringBuilder stringBuilder0, int v) {
        stringBuilder0.append("(01)");
        stringBuilder0.append('9');
        this.encodeCompressedGtinWithoutAI(stringBuilder0, v, stringBuilder0.length());
    }

    final void encodeCompressedGtinWithoutAI(StringBuilder stringBuilder0, int v, int v1) {
        for(int v2 = 0; v2 < 4; ++v2) {
            int v3 = this.getGeneralDecoder().extractNumericValueFromBitArray(v2 * 10 + v, 10);
            if(v3 / 100 == 0) {
                stringBuilder0.append('0');
            }
            if(v3 / 10 == 0) {
                stringBuilder0.append('0');
            }
            stringBuilder0.append(v3);
        }
        AI01decoder.appendCheckDigit(stringBuilder0, v1);
    }
}

