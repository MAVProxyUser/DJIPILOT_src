package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.MpegAudioHeader;
import com.google.android.exoplayer.util.ParsableByteArray;

final class MpegAudioReader extends ElementaryStreamReader {
    private static final int HEADER_SIZE;
    private static final int STATE_FINDING_HEADER;
    private static final int STATE_READING_FRAME;
    private static final int STATE_READING_HEADER;
    private int frameBytesRead;
    private long frameDurationUs;
    private int frameSize;
    private boolean hasOutputFormat;
    private final MpegAudioHeader header;
    private final ParsableByteArray headerScratch;
    private boolean lastByteWasFF;
    private int state;
    private long timeUs;

    public MpegAudioReader(TrackOutput trackOutput0) {
        super(trackOutput0);
        this.state = 0;
        this.headerScratch = new ParsableByteArray(4);
        this.headerScratch.data[0] = -1;
        this.header = new MpegAudioHeader();
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray0) {
    }

    private void findHeader(ParsableByteArray parsableByteArray0) {
        byte[] arr_b = parsableByteArray0.data;
        int v = parsableByteArray0.getPosition();
        int v1 = parsableByteArray0.limit();
        while(v < v1) {
            boolean z = (arr_b[v] & 0xFF) == 0xFF;
            int v2 = !this.lastByteWasFF || (arr_b[v] & 0xE0) != 0xE0 ? 0 : 1;
            this.lastByteWasFF = z;
            if(v2 != 0) {
                parsableByteArray0.setPosition(v + 1);
                this.lastByteWasFF = false;
                this.headerScratch.data[1] = arr_b[v];
                this.frameBytesRead = 2;
                this.state = 1;
                return;
            }
            ++v;
        }
        parsableByteArray0.setPosition(v1);
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetStarted(long v, boolean z) {
    }

    private void readFrameRemainder(ParsableByteArray parsableByteArray0) {
    }

    private void readHeaderRemainder(ParsableByteArray parsableByteArray0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
        this.state = 0;
        this.frameBytesRead = 0;
        this.lastByteWasFF = false;
    }
}

