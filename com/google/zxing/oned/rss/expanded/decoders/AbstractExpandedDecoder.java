package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

public abstract class AbstractExpandedDecoder {
    private final GeneralAppIdDecoder generalDecoder;
    private final BitArray information;

    AbstractExpandedDecoder(BitArray bitArray0) {
        this.information = bitArray0;
        this.generalDecoder = new GeneralAppIdDecoder(bitArray0);
    }

    public static AbstractExpandedDecoder createDecoder(BitArray bitArray0) {
    }

    protected final GeneralAppIdDecoder getGeneralDecoder() {
    }

    protected final BitArray getInformation() {
    }

    public abstract String parseInformation() throws NotFoundException, FormatException;
}

