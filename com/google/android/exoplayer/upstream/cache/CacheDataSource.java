package com.google.android.exoplayer.upstream.cache;

import android.net.Uri;
import com.google.android.exoplayer.upstream.DataSink;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import java.io.IOException;

public final class CacheDataSource implements DataSource {
    public interface EventListener {
        void onCachedBytesRead(long arg1, long arg2);
    }

    private static final String TAG;
    private final boolean blockOnCache;
    private long bytesRemaining;
    private final Cache cache;
    private final DataSource cacheReadDataSource;
    private final DataSource cacheWriteDataSource;
    private DataSource currentDataSource;
    private final EventListener eventListener;
    private int flags;
    private boolean ignoreCache;
    private final boolean ignoreCacheOnError;
    private String key;
    private CacheSpan lockedSpan;
    private long readPosition;
    private long totalCachedBytesRead;
    private final DataSource upstreamDataSource;
    private Uri uri;

    public CacheDataSource(Cache cache0, DataSource dataSource0, DataSource dataSource1, DataSink dataSink0, boolean z, boolean z1, EventListener cacheDataSource$EventListener0) {
    }

    public CacheDataSource(Cache cache0, DataSource dataSource0, boolean z, boolean z1) {
    }

    public CacheDataSource(Cache cache0, DataSource dataSource0, boolean z, boolean z1, long v) {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public void close() throws IOException {
    }

    private void closeCurrentSource() throws IOException {
    }

    private void handleBeforeThrow(IOException iOException0) {
    }

    private void notifyBytesRead() {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec0) throws IOException {
    }

    private void openNextSource() throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

