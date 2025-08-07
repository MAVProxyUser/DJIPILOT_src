package com.google.android.exoplayer.hls;

import android.util.SparseArray;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.SampleHolder;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.extractor.DefaultTrackOutput;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.upstream.Allocator;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.MimeTypes;
import java.io.IOException;

public final class HlsExtractorWrapper implements ExtractorOutput {
    private final int adaptiveMaxHeight;
    private final int adaptiveMaxWidth;
    private Allocator allocator;
    private final Extractor extractor;
    public final Format format;
    private boolean prepared;
    private MediaFormat[] sampleQueueFormats;
    private final SparseArray sampleQueues;
    private final boolean shouldSpliceIn;
    private boolean spliceConfigured;
    public final long startTimeUs;
    private volatile boolean tracksBuilt;
    public final int trigger;

    public HlsExtractorWrapper(int v, Format format0, long v1, Extractor extractor0, boolean z, int v2, int v3) {
    }

    public void clear() {
    }

    public final void configureSpliceTo(HlsExtractorWrapper hlsExtractorWrapper0) {
    }

    public void discardUntil(int v, long v1) {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public void drmInitData(DrmInitData drmInitData0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public void endTracks() {
        this.tracksBuilt = true;
    }

    public long getLargestParsedTimestampUs() {
        long v = 0x8000000000000000L;
        for(int v1 = 0; v1 < this.sampleQueues.size(); ++v1) {
            v = Math.max(v, ((DefaultTrackOutput)this.sampleQueues.valueAt(v1)).getLargestParsedTimestampUs());
        }
        return v;
    }

    public MediaFormat getMediaFormat(int v) {
    }

    public boolean getSample(int v, SampleHolder sampleHolder0) {
    }

    public int getTrackCount() {
    }

    public boolean hasSamples(int v) {
        Assertions.checkState(this.isPrepared());
        return ((DefaultTrackOutput)this.sampleQueues.valueAt(v)).isEmpty() ^ 1;
    }

    public void init(Allocator allocator0) {
        this.allocator = allocator0;
        this.extractor.init(this);
    }

    public boolean isPrepared() {
        if(!this.prepared && (this.tracksBuilt)) {
            for(int v1 = 0; v1 < this.sampleQueues.size(); ++v1) {
                if(!((DefaultTrackOutput)this.sampleQueues.valueAt(v1)).hasFormat()) {
                    return false;
                }
            }
            this.prepared = true;
            this.sampleQueueFormats = new MediaFormat[this.sampleQueues.size()];
            for(int v = 0; v < this.sampleQueueFormats.length; ++v) {
                MediaFormat mediaFormat0 = ((DefaultTrackOutput)this.sampleQueues.valueAt(v)).getFormat();
                if((MimeTypes.isVideo(mediaFormat0.mimeType)) && (this.adaptiveMaxWidth != -1 || this.adaptiveMaxHeight != -1)) {
                    mediaFormat0 = mediaFormat0.copyWithMaxVideoDimensions(this.adaptiveMaxWidth, this.adaptiveMaxHeight);
                }
                this.sampleQueueFormats[v] = mediaFormat0;
            }
        }
        return this.prepared;
    }

    public int read(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public void seekMap(SeekMap seekMap0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public TrackOutput track(int v) {
    }
}

