package com.google.android.exoplayer.upstream;

import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.Predicate;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

public class DefaultHttpDataSource implements HttpDataSource {
    private static final Pattern CONTENT_RANGE_HEADER;
    public static final int DEFAULT_CONNECT_TIMEOUT_MILLIS;
    public static final int DEFAULT_READ_TIMEOUT_MILLIS;
    private static final int MAX_REDIRECTS;
    private static final String TAG;
    private final boolean allowCrossProtocolRedirects;
    private long bytesRead;
    private long bytesSkipped;
    private long bytesToRead;
    private long bytesToSkip;
    private final int connectTimeoutMillis;
    private HttpURLConnection connection;
    private final Predicate contentTypePredicate;
    private DataSpec dataSpec;
    private InputStream inputStream;
    private final TransferListener listener;
    private boolean opened;
    private final int readTimeoutMillis;
    private final HashMap requestProperties;
    private static final AtomicReference skipBufferReference;
    private final String userAgent;

    static {
    }

    public DefaultHttpDataSource(String s, Predicate predicate0) {
    }

    public DefaultHttpDataSource(String s, Predicate predicate0, TransferListener transferListener0) {
    }

    public DefaultHttpDataSource(String s, Predicate predicate0, TransferListener transferListener0, int v, int v1) {
    }

    public DefaultHttpDataSource(String s, Predicate predicate0, TransferListener transferListener0, int v, int v1, boolean z) {
    }

    protected final long bytesRead() {
    }

    protected final long bytesRemaining() {
    }

    protected final long bytesSkipped() {
    }

    @Override  // com.google.android.exoplayer.upstream.HttpDataSource
    public void clearAllRequestProperties() {
    }

    @Override  // com.google.android.exoplayer.upstream.HttpDataSource
    public void clearRequestProperty(String s) {
    }

    @Override  // com.google.android.exoplayer.upstream.HttpDataSource
    public void close() throws HttpDataSourceException {
    }

    private void closeConnectionQuietly() {
    }

    protected final HttpURLConnection getConnection() {
        return this.connection;
    }

    private static long getContentLength(HttpURLConnection httpURLConnection0) {
    }

    @Override  // com.google.android.exoplayer.upstream.HttpDataSource
    public Map getResponseHeaders() {
    }

    @Override  // com.google.android.exoplayer.upstream.UriDataSource
    public String getUri() {
        return this.connection == null ? null : this.connection.getURL().toString();
    }

    private static URL handleRedirect(URL uRL0, String s) throws IOException {
    }

    private HttpURLConnection makeConnection(DataSpec dataSpec0) throws IOException {
    }

    private HttpURLConnection makeConnection(URL uRL0, byte[] arr_b, long v, long v1, boolean z, boolean z1) throws IOException {
    }

    @Override  // com.google.android.exoplayer.upstream.HttpDataSource
    public long open(DataSpec dataSpec0) throws HttpDataSourceException {
    }

    @Override  // com.google.android.exoplayer.upstream.HttpDataSource
    public int read(byte[] arr_b, int v, int v1) throws HttpDataSourceException {
    }

    private int readInternal(byte[] arr_b, int v, int v1) throws IOException {
        long v2 = this.bytesToRead;
        if(v2 != -1L) {
            v1 = (int)Math.min(v1, v2 - this.bytesRead);
        }
        if(v1 == 0) {
            return -1;
        }
        int v3 = this.inputStream.read(arr_b, v, v1);
        if(v3 == -1) {
            if(this.bytesToRead != -1L && this.bytesToRead != this.bytesRead) {
                throw new EOFException();
            }
            return -1;
        }
        this.bytesRead += (long)v3;
        TransferListener transferListener0 = this.listener;
        if(transferListener0 != null) {
            transferListener0.onBytesTransferred(v3);
        }
        return v3;
    }

    @Override  // com.google.android.exoplayer.upstream.HttpDataSource
    public void setRequestProperty(String s, String s1) {
        Assertions.checkNotNull(s);
        Assertions.checkNotNull(s1);
        HashMap hashMap0 = this.requestProperties;
        synchronized(hashMap0) {
            this.requestProperties.put(s, s1);
            return;
        }
    }

    private void skipInternal() throws IOException {
    }
}

