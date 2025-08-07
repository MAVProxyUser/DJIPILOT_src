package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public final class AdtsExtractor implements Extractor {
    private static final int ID3_TAG;
    private static final int MAX_PACKET_SIZE;
    private static final int MAX_SNIFF_BYTES;
    private AdtsReader adtsReader;
    private final long firstSampleTimestampUs;
    private final ParsableByteArray packetBuffer;
    private boolean startedPacket;

    static {
    }

    public AdtsExtractor() {
    }

    public AdtsExtractor(long v) {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput extractorOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }
}

