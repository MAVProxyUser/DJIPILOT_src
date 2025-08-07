package com.google.android.exoplayer.extractor;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.SampleHolder;
import com.google.android.exoplayer.upstream.Allocator;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public class DefaultTrackOutput implements TrackOutput {
    private volatile MediaFormat format;
    private volatile long largestParsedTimestampUs;
    private long lastReadTimeUs;
    private boolean needKeyframe;
    private final RollingSampleBuffer rollingBuffer;
    private final SampleHolder sampleInfoHolder;
    private long spliceOutTimeUs;

    public DefaultTrackOutput(Allocator allocator0) {
    }

    private boolean advanceToEligibleSample() {
    }

    public void clear() {
    }

    public boolean configureSpliceTo(DefaultTrackOutput defaultTrackOutput0) {
    }

    public void discardUntil(long v) {
    }

    public void discardUpstreamSamples(int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void format(MediaFormat mediaFormat0) {
    }

    public MediaFormat getFormat() {
    }

    public long getLargestParsedTimestampUs() {
    }

    public int getReadIndex() {
    }

    public boolean getSample(SampleHolder sampleHolder0) {
    }

    public int getWriteIndex() {
    }

    public boolean hasFormat() {
    }

    public boolean isEmpty() {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public int sampleData(ExtractorInput extractorInput0, int v, boolean z) throws IOException, InterruptedException {
        return this.rollingBuffer.appendData(extractorInput0, v, z);
    }

    public int sampleData(DataSource dataSource0, int v, boolean z) throws IOException {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void sampleData(ParsableByteArray parsableByteArray0, int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void sampleMetadata(long v, int v1, int v2, int v3, byte[] arr_b) {
    }

    public boolean skipToKeyframeBefore(long v) {
    }
}

