package com.google.android.exoplayer.upstream;

import android.text.TextUtils;
import com.google.android.exoplayer.util.Predicate;
import com.google.android.exoplayer.util.Util;
import java.io.IOException;
import java.util.Map;

public interface HttpDataSource extends UriDataSource {
    public static class HttpDataSourceException extends IOException {
        public final DataSpec dataSpec;

        public HttpDataSourceException(DataSpec dataSpec0) {
        }

        public HttpDataSourceException(IOException iOException0, DataSpec dataSpec0) {
        }

        public HttpDataSourceException(String s, DataSpec dataSpec0) {
            super(s);
            this.dataSpec = dataSpec0;
        }

        public HttpDataSourceException(String s, IOException iOException0, DataSpec dataSpec0) {
        }
    }

    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        public InvalidContentTypeException(String s, DataSpec dataSpec0) {
        }
    }

    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map headerFields;
        public final int responseCode;

        public InvalidResponseCodeException(int v, Map map0, DataSpec dataSpec0) {
        }
    }

    public static final Predicate REJECT_PAYWALL_TYPES;

    static {
    }

    void clearAllRequestProperties();

    void clearRequestProperty(String arg1);

    @Override  // com.google.android.exoplayer.upstream.DataSource
    void close() throws HttpDataSourceException;

    Map getResponseHeaders();

    @Override  // com.google.android.exoplayer.upstream.DataSource
    long open(DataSpec arg1) throws HttpDataSourceException;

    @Override  // com.google.android.exoplayer.upstream.DataSource
    int read(byte[] arg1, int arg2, int arg3) throws HttpDataSourceException;

    void setRequestProperty(String arg1, String arg2);

    final class com.google.android.exoplayer.upstream.HttpDataSource.1 implements Predicate {
        @Override  // com.google.android.exoplayer.util.Predicate
        public boolean evaluate(Object object0) {
        }

        public boolean evaluate(String s) {
            String s1 = Util.toLowerInvariant(s);
            return !TextUtils.isEmpty(s1) && (!s1.contains("text") || (s1.contains("text/vtt"))) && !s1.contains("html") && !s1.contains("xml");
        }
    }

}

