package com.google.android.exoplayer.upstream.cache;

import com.google.android.exoplayer.upstream.DataSink;
import com.google.android.exoplayer.upstream.DataSpec;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public final class CacheDataSink implements DataSink {
    public static class CacheDataSinkException extends IOException {
        public CacheDataSinkException(IOException iOException0) {
        }
    }

    private final Cache cache;
    private DataSpec dataSpec;
    private long dataSpecBytesWritten;
    private File file;
    private final long maxCacheFileSize;
    private FileOutputStream outputStream;
    private long outputStreamBytesWritten;

    public CacheDataSink(Cache cache0, long v) {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSink
    public void close() throws CacheDataSinkException {
    }

    private void closeCurrentOutputStream() throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSink
    public DataSink open(DataSpec dataSpec0) throws CacheDataSinkException {
    }

    private void openNextOutputStream() throws FileNotFoundException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSink
    public void write(byte[] arr_b, int v, int v1) throws CacheDataSinkException {
    }
}

