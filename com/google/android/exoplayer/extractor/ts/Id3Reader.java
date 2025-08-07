package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;

final class Id3Reader extends ElementaryStreamReader {
    private static final int ID3_HEADER_SIZE;
    private final ParsableByteArray id3Header;
    private int sampleBytesRead;
    private int sampleSize;
    private long sampleTimeUs;
    private boolean writingSample;

    public Id3Reader(TrackOutput trackOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetStarted(long v, boolean z) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
    }
}

