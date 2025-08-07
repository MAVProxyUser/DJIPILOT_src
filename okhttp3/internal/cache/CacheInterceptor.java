package okhttp3.internal.cache;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.Interceptor.Chain;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Source;
import okio.Timeout;

public final class CacheInterceptor implements Interceptor {
    final InternalCache cache;

    public CacheInterceptor(InternalCache internalCache0) {
    }

    private Response cacheWritingResponse(CacheRequest cacheRequest0, Response response0) throws IOException {

        class okhttp3.internal.cache.CacheInterceptor.1 implements Source {
            boolean cacheRequestClosed;
            final BufferedSink val$cacheBody;
            final CacheRequest val$cacheRequest;
            final BufferedSource val$source;

            okhttp3.internal.cache.CacheInterceptor.1(CacheInterceptor cacheInterceptor0, BufferedSource bufferedSource0, CacheRequest cacheRequest0, BufferedSink bufferedSink0) {
            }

            @Override  // okio.Source
            public void close() throws IOException {
                if(!this.cacheRequestClosed && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    this.cacheRequestClosed = true;
                    this.val$cacheRequest.abort();
                }
                this.val$source.close();
            }

            @Override  // okio.Source
            public long read(Buffer buffer0, long v) throws IOException {
            }

            @Override  // okio.Source
            public Timeout timeout() {
                return this.val$source.timeout();
            }
        }

    }

    private static Headers combine(Headers headers0, Headers headers1) {
    }

    @Override  // okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }

    static boolean isContentSpecificHeader(String s) {
    }

    static boolean isEndToEnd(String s) {
        return !"Connection".equalsIgnoreCase(s) && !"Keep-Alive".equalsIgnoreCase(s) && !"Proxy-Authenticate".equalsIgnoreCase(s) && !"Proxy-Authorization".equalsIgnoreCase(s) && !"TE".equalsIgnoreCase(s) && !"Trailers".equalsIgnoreCase(s) && !"Transfer-Encoding".equalsIgnoreCase(s) && !"Upgrade".equalsIgnoreCase(s);
    }

    private static Response stripBody(Response response0) {
    }
}

