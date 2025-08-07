package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public final class ChunkExtractorWrapper implements ExtractorOutput, TrackOutput {
    public interface SingleTrackOutput extends TrackOutput {
        void drmInitData(DrmInitData arg1);

        void seekMap(SeekMap arg1);
    }

    private final Extractor extractor;
    private boolean extractorInitialized;
    private SingleTrackOutput output;
    private boolean seenTrack;

    public ChunkExtractorWrapper(Extractor extractor0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public void drmInitData(DrmInitData drmInitData0) {
        this.output.drmInitData(drmInitData0);
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public void endTracks() {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void format(MediaFormat mediaFormat0) {
    }

    public void init(SingleTrackOutput chunkExtractorWrapper$SingleTrackOutput0) {
    }

    public int read(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public int sampleData(ExtractorInput extractorInput0, int v, boolean z) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void sampleData(ParsableByteArray parsableByteArray0, int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void sampleMetadata(long v, int v1, int v2, int v3, byte[] arr_b) {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public void seekMap(SeekMap seekMap0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public TrackOutput track(int v) {
    }
}

