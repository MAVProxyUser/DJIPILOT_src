package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

final class AI013x0x1xDecoder extends AI01weightDecoder {
    private static final int DATE_SIZE;
    private static final int HEADER_SIZE;
    private static final int WEIGHT_SIZE;
    private final String dateCode;
    private final String firstAIdigits;

    AI013x0x1xDecoder(BitArray bitArray0, String s, String s1) {
    }

    @Override  // com.google.zxing.oned.rss.expanded.decoders.AI01weightDecoder
    protected void addWeightCode(StringBuilder stringBuilder0, int v) {
    }

    @Override  // com.google.zxing.oned.rss.expanded.decoders.AI01weightDecoder
    protected int checkWeight(int v) {
    }

    private void encodeCompressedDate(StringBuilder stringBuilder0, int v) {
    }

    @Override  // com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder
    public String parseInformation() throws NotFoundException {
    }
}

