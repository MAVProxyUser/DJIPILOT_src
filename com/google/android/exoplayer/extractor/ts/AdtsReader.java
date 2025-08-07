package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableBitArray;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.util.Arrays;

final class AdtsReader extends ElementaryStreamReader {
    private static final int CRC_SIZE;
    private static final int HEADER_SIZE;
    private static final int ID3_HEADER_SIZE;
    private static final byte[] ID3_IDENTIFIER;
    private static final int ID3_SIZE_OFFSET;
    private static final int MATCH_STATE_FF;
    private static final int MATCH_STATE_I;
    private static final int MATCH_STATE_ID;
    private static final int MATCH_STATE_START;
    private static final int MATCH_STATE_VALUE_SHIFT;
    private static final int STATE_FINDING_SAMPLE;
    private static final int STATE_READING_ADTS_HEADER;
    private static final int STATE_READING_ID3_HEADER;
    private static final int STATE_READING_SAMPLE;
    private static final String TAG;
    private final ParsableBitArray adtsScratch;
    private int bytesRead;
    private TrackOutput currentOutput;
    private long currentSampleDuration;
    private boolean hasCrc;
    private boolean hasOutputFormat;
    private final ParsableByteArray id3HeaderBuffer;
    private final TrackOutput id3Output;
    private int matchState;
    private long sampleDurationUs;
    private int sampleSize;
    private int state;
    private long timeUs;

    static {
        AdtsReader.ID3_IDENTIFIER = new byte[]{73, 68, 51};
    }

    public AdtsReader(TrackOutput trackOutput0, TrackOutput trackOutput1) {
        super(trackOutput0);
        this.id3Output = trackOutput1;
        trackOutput1.format(MediaFormat.createId3Format());
        this.adtsScratch = new ParsableBitArray(new byte[7]);
        this.id3HeaderBuffer = new ParsableByteArray(Arrays.copyOf(AdtsReader.ID3_IDENTIFIER, 10));
        this.setFindingSampleState();
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray0) {
    }

    private boolean continueRead(ParsableByteArray parsableByteArray0, byte[] arr_b, int v) {
    }

    private void findNextSample(ParsableByteArray parsableByteArray0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetStarted(long v, boolean z) {
    }

    private void parseAdtsHeader() {
    }

    private void parseId3Header() {
    }

    private void readSample(ParsableByteArray parsableByteArray0) {
        int v = Math.min(parsableByteArray0.bytesLeft(), this.sampleSize - this.bytesRead);
        this.currentOutput.sampleData(parsableByteArray0, v);
        this.bytesRead += v;
        int v1 = this.sampleSize;
        if(this.bytesRead == v1) {
            this.currentOutput.sampleMetadata(this.timeUs, 1, v1, 0, null);
            this.timeUs += this.currentSampleDuration;
            this.setFindingSampleState();
        }
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
    }

    private void setFindingSampleState() {
    }

    private void setReadingAdtsHeaderState() {
    }

    private void setReadingId3HeaderState() {
    }

    private void setReadingSampleState(TrackOutput trackOutput0, long v, int v1, int v2) {
        this.state = 3;
        this.bytesRead = v1;
        this.currentOutput = trackOutput0;
        this.currentSampleDuration = v;
        this.sampleSize = v2;
    }
}

