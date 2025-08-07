package com.google.android.exoplayer.upstream;

import android.content.Context;
import java.io.IOException;

public final class DefaultUriDataSource implements UriDataSource {
    private static final String SCHEME_ASSET;
    private static final String SCHEME_CONTENT;
    private final UriDataSource assetDataSource;
    private final UriDataSource contentDataSource;
    private UriDataSource dataSource;
    private final UriDataSource fileDataSource;
    private final UriDataSource httpDataSource;

    public DefaultUriDataSource(Context context0, TransferListener transferListener0, UriDataSource uriDataSource0) {
    }

    public DefaultUriDataSource(Context context0, TransferListener transferListener0, String s) {
    }

    public DefaultUriDataSource(Context context0, TransferListener transferListener0, String s, boolean z) {
    }

    public DefaultUriDataSource(Context context0, String s) {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public void close() throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.UriDataSource
    public String getUri() {
        return this.dataSource == null ? null : this.dataSource.getUri();
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec0) throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

