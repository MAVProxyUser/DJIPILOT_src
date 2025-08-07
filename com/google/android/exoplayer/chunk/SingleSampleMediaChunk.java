package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import java.io.IOException;

public final class SingleSampleMediaChunk extends BaseMediaChunk {
    private volatile int bytesLoaded;
    private volatile boolean loadCanceled;
    private final DrmInitData sampleDrmInitData;
    private final MediaFormat sampleFormat;

    public SingleSampleMediaChunk(DataSource dataSource0, DataSpec dataSpec0, int v, Format format0, long v1, long v2, int v3, MediaFormat mediaFormat0, DrmInitData drmInitData0, int v4) {
        super(dataSource0, dataSpec0, v, format0, v1, v2, v3, true, v4);
        this.sampleFormat = mediaFormat0;
        this.sampleDrmInitData = drmInitData0;
    }

    @Override  // com.google.android.exoplayer.chunk.Chunk
    public long bytesLoaded() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public void cancelLoad() {
    }

    @Override  // com.google.android.exoplayer.chunk.BaseMediaChunk
    public DrmInitData getDrmInitData() {
    }

    @Override  // com.google.android.exoplayer.chunk.BaseMediaChunk
    public MediaFormat getMediaFormat() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public boolean isLoadCanceled() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public void load() throws IOException, InterruptedException {
    }
}

