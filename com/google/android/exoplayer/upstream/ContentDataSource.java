package com.google.android.exoplayer.upstream;

import android.content.ContentResolver;
import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

public final class ContentDataSource implements UriDataSource {
    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException iOException0) {
            super(iOException0);
        }
    }

    private long bytesRemaining;
    private InputStream inputStream;
    private final TransferListener listener;
    private boolean opened;
    private final ContentResolver resolver;
    private String uriString;

    public ContentDataSource(Context context0) {
        this(context0, null);
    }

    public ContentDataSource(Context context0, TransferListener transferListener0) {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public void close() throws ContentDataSourceException {
    }

    @Override  // com.google.android.exoplayer.upstream.UriDataSource
    public String getUri() {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec0) throws ContentDataSourceException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] arr_b, int v, int v1) throws ContentDataSourceException {
    }
}

