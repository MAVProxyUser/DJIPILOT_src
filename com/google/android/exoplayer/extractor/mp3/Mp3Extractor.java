package com.google.android.exoplayer.extractor.mp3;

import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.GaplessInfo;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.MpegAudioHeader;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public final class Mp3Extractor implements Extractor {
    interface Seeker extends SeekMap {
        long getDurationUs();

        long getTimeUs(long arg1);
    }

    private static final int HEADER_MASK;
    private static final int INFO_HEADER;
    private static final int MAX_SNIFF_BYTES;
    private static final int MAX_SYNC_BYTES;
    private static final int VBRI_HEADER;
    private static final int XING_HEADER;
    private long basisTimeUs;
    private ExtractorOutput extractorOutput;
    private final long forcedFirstSampleTimestampUs;
    private GaplessInfo gaplessInfo;
    private int sampleBytesRemaining;
    private int samplesRead;
    private final ParsableByteArray scratch;
    private Seeker seeker;
    private final MpegAudioHeader synchronizedHeader;
    private int synchronizedHeaderData;
    private TrackOutput trackOutput;

    static {
    }

    public Mp3Extractor() {
        this(-1L);
    }

    public Mp3Extractor(long v) {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput extractorOutput0) {
    }

    private boolean maybeResynchronize(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
    }

    private int readSample(ExtractorInput extractorInput0) throws IOException, InterruptedException {
        if(this.sampleBytesRemaining == 0) {
            if(!this.maybeResynchronize(extractorInput0)) {
                return -1;
            }
            if(this.basisTimeUs == -1L) {
                this.basisTimeUs = this.seeker.getTimeUs(extractorInput0.getPosition());
                if(this.forcedFirstSampleTimestampUs != -1L) {
                    long v = this.seeker.getTimeUs(0L);
                    this.basisTimeUs += this.forcedFirstSampleTimestampUs - v;
                }
            }
            this.sampleBytesRemaining = this.synchronizedHeader.frameSize;
        }
        int v1 = this.trackOutput.sampleData(extractorInput0, this.sampleBytesRemaining, true);
        if(v1 == -1) {
            return -1;
        }
        this.sampleBytesRemaining -= v1;
        if(this.sampleBytesRemaining > 0) {
            return 0;
        }
        this.trackOutput.sampleMetadata(this.basisTimeUs + ((long)this.samplesRead) * 1000000L / ((long)this.synchronizedHeader.sampleRate), 1, this.synchronizedHeader.frameSize, 0, null);
        this.samplesRead += this.synchronizedHeader.samplesPerFrame;
        this.sampleBytesRemaining = 0;
        return 0;
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
    }

    private void setupSeeker(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    private boolean synchronize(ExtractorInput extractorInput0, boolean z) throws IOException, InterruptedException {
    }

    private boolean synchronizeCatchingEndOfInput(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }
}

