package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

final class AI01AndOtherAIs extends AI01decoder {
    private static final int HEADER_SIZE;

    AI01AndOtherAIs(BitArray bitArray0) {
    }

    @Override  // com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder
    public String parseInformation() throws NotFoundException, FormatException {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("(01)");
        stringBuilder0.append(this.getGeneralDecoder().extractNumericValueFromBitArray(4, 4));
        this.encodeCompressedGtinWithoutAI(stringBuilder0, 8, stringBuilder0.length());
        return this.getGeneralDecoder().decodeAllCodes(stringBuilder0, 0x30);
    }
}

