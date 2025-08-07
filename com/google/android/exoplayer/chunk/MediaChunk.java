package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;

public abstract class MediaChunk extends Chunk {
    public final int chunkIndex;
    public final long endTimeUs;
    public final long startTimeUs;

    public MediaChunk(DataSource dataSource0, DataSpec dataSpec0, int v, Format format0, long v1, long v2, int v3) {
    }

    public MediaChunk(DataSource dataSource0, DataSpec dataSpec0, int v, Format format0, long v1, long v2, int v3, int v4) {
    }

    public int getNextChunkIndex() {
    }
}

