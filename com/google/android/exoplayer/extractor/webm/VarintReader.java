package com.google.android.exoplayer.extractor.webm;

import com.google.android.exoplayer.extractor.ExtractorInput;
import java.io.IOException;

final class VarintReader {
    private static final int STATE_BEGIN_READING;
    private static final int STATE_READ_CONTENTS;
    private static final long[] VARINT_LENGTH_MASKS;
    private int length;
    private final byte[] scratch;
    private int state;

    static {
    }

    public static long assembleVarint(byte[] arr_b, int v, boolean z) {
    }

    public int getLastLength() {
    }

    public static int parseUnsignedVarintLength(int v) {
    }

    public long readUnsignedVarint(ExtractorInput extractorInput0, boolean z, boolean z1, int v) throws IOException, InterruptedException {
    }

    public void reset() {
    }
}

