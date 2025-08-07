package com.google.android.exoplayer.hls;

import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import java.io.IOException;
import javax.crypto.CipherInputStream;

final class Aes128DataSource implements DataSource {
    private CipherInputStream cipherInputStream;
    private final byte[] encryptionIv;
    private final byte[] encryptionKey;
    private final DataSource upstream;

    public Aes128DataSource(DataSource dataSource0, byte[] arr_b, byte[] arr_b1) {
        this.upstream = dataSource0;
        this.encryptionKey = arr_b;
        this.encryptionIv = arr_b1;
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public void close() throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec0) throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

