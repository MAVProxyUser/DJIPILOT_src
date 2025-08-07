package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

public final class InitializationChunk extends Chunk implements SingleTrackOutput {
    private volatile int bytesLoaded;
    private DrmInitData drmInitData;
    private final ChunkExtractorWrapper extractorWrapper;
    private volatile boolean loadCanceled;
    private MediaFormat mediaFormat;
    private SeekMap seekMap;

    public InitializationChunk(DataSource dataSource0, DataSpec dataSpec0, int v, Format format0, ChunkExtractorWrapper chunkExtractorWrapper0) {
    }

    public InitializationChunk(DataSource dataSource0, DataSpec dataSpec0, int v, Format format0, ChunkExtractorWrapper chunkExtractorWrapper0, int v1) {
    }

    @Override  // com.google.android.exoplayer.chunk.Chunk
    public long bytesLoaded() {
        return (long)this.bytesLoaded;
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public void cancelLoad() {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkExtractorWrapper$SingleTrackOutput
    public void drmInitData(DrmInitData drmInitData0) {
        this.drmInitData = drmInitData0;
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void format(MediaFormat mediaFormat0) {
    }

    public DrmInitData getDrmInitData() {
    }

    public MediaFormat getFormat() {
    }

    public SeekMap getSeekMap() {
    }

    public boolean hasDrmInitData() {
    }

    public boolean hasFormat() {
        return this.mediaFormat != null;
    }

    public boolean hasSeekMap() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public boolean isLoadCanceled() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public void load() throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public int sampleData(ExtractorInput extractorInput0, int v, boolean z) throws IOException, InterruptedException {
        throw new IllegalStateException("Unexpected sample data in initialization chunk");
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void sampleData(ParsableByteArray parsableByteArray0, int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.TrackOutput
    public void sampleMetadata(long v, int v1, int v2, int v3, byte[] arr_b) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkExtractorWrapper$SingleTrackOutput
    public void seekMap(SeekMap seekMap0) {
    }
}

