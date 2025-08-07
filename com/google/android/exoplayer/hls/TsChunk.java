package com.google.android.exoplayer.hls;

import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.chunk.MediaChunk;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import java.io.IOException;

public final class TsChunk extends MediaChunk {
    private int bytesLoaded;
    public final int discontinuitySequenceNumber;
    public final HlsExtractorWrapper extractorWrapper;
    private final boolean isEncrypted;
    private volatile boolean loadCanceled;

    public TsChunk(DataSource dataSource0, DataSpec dataSpec0, int v, Format format0, long v1, long v2, int v3, int v4, HlsExtractorWrapper hlsExtractorWrapper0, byte[] arr_b, byte[] arr_b1) {
        super(TsChunk.buildDataSource(dataSource0, arr_b, arr_b1), dataSpec0, v, format0, v1, v2, v3);
        this.discontinuitySequenceNumber = v4;
        this.extractorWrapper = hlsExtractorWrapper0;
        this.isEncrypted = this.dataSource instanceof Aes128DataSource;
    }

    private static DataSource buildDataSource(DataSource dataSource0, byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // com.google.android.exoplayer.chunk.Chunk
    public long bytesLoaded() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public void cancelLoad() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public boolean isLoadCanceled() {
        return this.loadCanceled;
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public void load() throws IOException, InterruptedException {
    }
}

