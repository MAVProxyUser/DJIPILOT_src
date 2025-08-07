package com.google.android.exoplayer.extractor;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public class DummyTrackOutput implements TrackOutput {
    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void format(MediaFormat mediaFormat0) {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public int sampleData(ExtractorInput extractorInput0, int v, boolean z) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void sampleData(ParsableByteArray parsableByteArray0, int v) {
        parsableByteArray0.skipBytes(v);
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void sampleMetadata(long v, int v1, int v2, int v3, byte[] arr_b) {
    }
}

