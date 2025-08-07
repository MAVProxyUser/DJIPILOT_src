package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;

final class DtsReader extends ElementaryStreamReader {
    private static final int HEADER_SIZE;
    private static final int STATE_FINDING_SYNC;
    private static final int STATE_READING_HEADER;
    private static final int STATE_READING_SAMPLE;
    private static final int SYNC_VALUE;
    private static final int SYNC_VALUE_SIZE;
    private int bytesRead;
    private final ParsableByteArray headerScratchBytes;
    private MediaFormat mediaFormat;
    private long sampleDurationUs;
    private int sampleSize;
    private int state;
    private int syncBytes;
    private long timeUs;

    public DtsReader(TrackOutput trackOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray0) {
    }

    private boolean continueRead(ParsableByteArray parsableByteArray0, byte[] arr_b, int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetStarted(long v, boolean z) {
    }

    private void parseHeader() {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
    }

    private boolean skipToNextSync(ParsableByteArray parsableByteArray0) {
    }
}

