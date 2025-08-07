package com.google.android.exoplayer.extractor.wav;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.extractor.TrackOutput;
import java.io.IOException;

public final class WavExtractor implements Extractor, SeekMap {
    private static final int MAX_INPUT_SIZE;
    private int bytesPerFrame;
    private ExtractorOutput extractorOutput;
    private int pendingBytes;
    private TrackOutput trackOutput;
    private WavHeader wavHeader;

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public long getPosition(long v) {
        return this.wavHeader.getPosition(v);
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput extractorOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
        if(this.wavHeader == null) {
            this.wavHeader = WavHeaderReader.peek(extractorInput0);
            WavHeader wavHeader0 = this.wavHeader;
            if(wavHeader0 != null) {
                this.bytesPerFrame = wavHeader0.getBytesPerFrame();
                goto label_7;
            }
            throw new ParserException("Error initializing WavHeader. Did you sniff first?");
        }
    label_7:
        if(!this.wavHeader.hasDataBounds()) {
            WavHeaderReader.skipToData(extractorInput0, this.wavHeader);
            this.trackOutput.format(MediaFormat.createAudioFormat(null, "audio/raw", this.wavHeader.getBitrate(), 0x8000, this.wavHeader.getDurationUs(), this.wavHeader.getNumChannels(), this.wavHeader.getSampleRateHz(), null, null));
            this.extractorOutput.seekMap(this);
        }
        int v = this.trackOutput.sampleData(extractorInput0, 0x8000 - this.pendingBytes, true);
        if(v != -1) {
            this.pendingBytes += v;
        }
        int v1 = this.pendingBytes / this.bytesPerFrame * this.bytesPerFrame;
        if(v1 > 0) {
            long v2 = extractorInput0.getPosition() - ((long)this.pendingBytes);
            this.pendingBytes -= v1;
            this.trackOutput.sampleMetadata(this.wavHeader.getTimeUs(v2), 1, v1, this.pendingBytes, null);
        }
        return v == -1 ? -1 : 0;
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

