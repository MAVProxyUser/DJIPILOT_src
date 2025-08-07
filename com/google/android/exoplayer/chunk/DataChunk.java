package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import java.io.IOException;

public abstract class DataChunk extends Chunk {
    private static final int READ_GRANULARITY;
    private byte[] data;
    private int limit;
    private volatile boolean loadCanceled;

    public DataChunk(DataSource dataSource0, DataSpec dataSpec0, int v, int v1, Format format0, int v2, byte[] arr_b) {
    }

    @Override  // com.google.android.exoplayer.chunk.Chunk
    public long bytesLoaded() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public final void cancelLoad() {
    }

    protected abstract void consume(byte[] arg1, int arg2) throws IOException;

    public byte[] getDataHolder() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public final boolean isLoadCanceled() {
        return this.loadCanceled;
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public final void load() throws IOException, InterruptedException {
    }

    private void maybeExpandData() {
    }
}

