package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public class ContainerMediaChunk extends BaseMediaChunk implements SingleTrackOutput {
    private final int adaptiveMaxHeight;
    private final int adaptiveMaxWidth;
    private volatile int bytesLoaded;
    private DrmInitData drmInitData;
    private final ChunkExtractorWrapper extractorWrapper;
    private volatile boolean loadCanceled;
    private MediaFormat mediaFormat;
    private final long sampleOffsetUs;

    public ContainerMediaChunk(DataSource dataSource0, DataSpec dataSpec0, int v, Format format0, long v1, long v2, int v3, long v4, ChunkExtractorWrapper chunkExtractorWrapper0, MediaFormat mediaFormat0, int v5, int v6, DrmInitData drmInitData0, boolean z, int v7) {
        super(dataSource0, dataSpec0, v, format0, v1, v2, v3, z, v7);
        this.extractorWrapper = chunkExtractorWrapper0;
        this.sampleOffsetUs = v4;
        this.adaptiveMaxWidth = v5;
        this.adaptiveMaxHeight = v6;
        this.mediaFormat = ContainerMediaChunk.getAdjustedMediaFormat(mediaFormat0, v4, v5, v6);
        this.drmInitData = drmInitData0;
    }

    @Override  // com.google.android.exoplayer.chunk.Chunk
    public final long bytesLoaded() {
        return (long)this.bytesLoaded;
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public final void cancelLoad() {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkExtractorWrapper$SingleTrackOutput
    public final void drmInitData(DrmInitData drmInitData0) {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public final void format(MediaFormat mediaFormat0) {
    }

    private static MediaFormat getAdjustedMediaFormat(MediaFormat mediaFormat0, long v, int v1, int v2) {
    }

    @Override  // com.google.android.exoplayer.chunk.BaseMediaChunk
    public final DrmInitData getDrmInitData() {
    }

    @Override  // com.google.android.exoplayer.chunk.BaseMediaChunk
    public final MediaFormat getMediaFormat() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public final boolean isLoadCanceled() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public final void load() throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public final int sampleData(ExtractorInput extractorInput0, int v, boolean z) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public final void sampleData(ParsableByteArray parsableByteArray0, int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public final void sampleMetadata(long v, int v1, int v2, int v3, byte[] arr_b) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkExtractorWrapper$SingleTrackOutput
    public final void seekMap(SeekMap seekMap0) {
    }
}

