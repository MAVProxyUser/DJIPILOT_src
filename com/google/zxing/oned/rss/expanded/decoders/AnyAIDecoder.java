package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

final class AnyAIDecoder extends AbstractExpandedDecoder {
    private static final int HEADER_SIZE;

    AnyAIDecoder(BitArray bitArray0) {
    }

    @Override  // com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder
    public String parseInformation() throws NotFoundException, FormatException {
        StringBuilder stringBuilder0 = new StringBuilder();
        return this.getGeneralDecoder().decodeAllCodes(stringBuilder0, 5);
    }
}

