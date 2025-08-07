package com.google.android.exoplayer.upstream;

import com.google.android.exoplayer.util.Assertions;
import java.io.IOException;
import java.io.InputStream;

public final class DataSourceInputStream extends InputStream {
    private boolean closed;
    private final DataSource dataSource;
    private final DataSpec dataSpec;
    private boolean opened;
    private final byte[] singleByteArray;

    public DataSourceInputStream(DataSource dataSource0, DataSpec dataSpec0) {
    }

    private void checkOpened() throws IOException {
    }

    @Override
    public void close() throws IOException {
        if(!this.closed) {
            this.dataSource.close();
            this.closed = true;
        }
    }

    public void open() throws IOException {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
        Assertions.checkState(((boolean)(this.closed ^ 1)));
        this.checkOpened();
        return this.dataSource.read(arr_b, v, v1);
    }

    @Override
    public long skip(long v) throws IOException {
    }
}

