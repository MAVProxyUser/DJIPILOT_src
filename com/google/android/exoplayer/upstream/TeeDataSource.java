package com.google.android.exoplayer.upstream;

import java.io.IOException;

public final class TeeDataSource implements DataSource {
    private final DataSink dataSink;
    private final DataSource upstream;

    public TeeDataSource(DataSource dataSource0, DataSink dataSink0) {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public void close() throws IOException {
        try {
            this.upstream.close();
        }
        catch(Throwable throwable0) {
            this.dataSink.close();
            throw throwable0;
        }
        this.dataSink.close();
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec0) throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

