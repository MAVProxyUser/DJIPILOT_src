package com.google.android.exoplayer.upstream;

import java.io.IOException;

public final class PriorityDataSource implements DataSource {
    private final int priority;
    private final DataSource upstream;

    public PriorityDataSource(int v, DataSource dataSource0) {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public void close() throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec0) throws IOException {
        NetworkLock.instance.proceedOrThrow(this.priority);
        return this.upstream.open(dataSpec0);
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

