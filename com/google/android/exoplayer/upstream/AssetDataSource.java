package com.google.android.exoplayer.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public final class AssetDataSource implements UriDataSource {
    public static final class AssetDataSourceException extends IOException {
        public AssetDataSourceException(IOException iOException0) {
        }
    }

    private final AssetManager assetManager;
    private long bytesRemaining;
    private InputStream inputStream;
    private final TransferListener listener;
    private boolean opened;
    private String uriString;

    public AssetDataSource(Context context0) {
        this(context0, null);
    }

    public AssetDataSource(Context context0, TransferListener transferListener0) {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public void close() throws AssetDataSourceException {
    }

    @Override  // com.google.android.exoplayer.upstream.UriDataSource
    public String getUri() {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec0) throws AssetDataSourceException {
        try {
            this.uriString = dataSpec0.uri.toString();
            String s = dataSpec0.uri.getPath();
            if(s.startsWith("/android_asset/")) {
                s = s.substring(15);
            }
            else if(s.startsWith("/")) {
                s = s.substring(1);
            }
            this.uriString = dataSpec0.uri.toString();
            this.inputStream = this.assetManager.open(s, 1);
            if(this.inputStream.skip(dataSpec0.position) < dataSpec0.position) {
                throw new EOFException();
            }
            if(dataSpec0.length == -1L) {
                this.bytesRemaining = (long)this.inputStream.available();
                if(this.bytesRemaining == 0x7FFFFFFFL) {
                    this.bytesRemaining = -1L;
                }
            }
            else {
                this.bytesRemaining = dataSpec0.length;
            }
        }
        catch(IOException iOException0) {
            throw new AssetDataSourceException(iOException0);
        }
        this.opened = true;
        TransferListener transferListener0 = this.listener;
        if(transferListener0 != null) {
            transferListener0.onTransferStart();
        }
        return this.bytesRemaining;
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] arr_b, int v, int v1) throws AssetDataSourceException {
    }
}

