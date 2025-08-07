package com.google.android.exoplayer.extractor.webm;

import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

final class Sniffer {
    private static final int ID_EBML;
    private static final int SEARCH_LENGTH;
    private int peekLength;
    private final ParsableByteArray scratch;

    public Sniffer() {
        this.scratch = new ParsableByteArray(8);
    }

    private long readUint(ExtractorInput extractorInput0) throws IOException, InterruptedException {
        int v = 0;
        extractorInput0.peekFully(this.scratch.data, 0, 1);
        int v1 = this.scratch.data[0] & 0xFF;
        if(v1 == 0) {
            return 0x8000000000000000L;
        }
        int v2 = 0x80;
        int v3;
        for(v3 = 0; (v1 & v2) == 0; ++v3) {
            v2 >>= 1;
        }
        int v4 = v1 & ~v2;
        extractorInput0.peekFully(this.scratch.data, 1, v3);
        while(v < v3) {
            ++v;
            v4 = (this.scratch.data[v] & 0xFF) + (v4 << 8);
        }
        this.peekLength += v3 + 1;
        return (long)v4;
    }

    public boolean sniff(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }
}

