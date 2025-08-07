package dji.thirdparty.okhttp3.internal.cache;

import dji.thirdparty.okhttp3.Headers;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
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

        class dji.thirdparty.okhttp3.internal.cache.CacheInterceptor.1 implements Source {
            boolean cacheRequestClosed;
            final BufferedSink val$cacheBody;
            final CacheRequest val$cacheRequest;
            final BufferedSource val$source;

            dji.thirdparty.okhttp3.internal.cache.CacheInterceptor.1(CacheInterceptor cacheInterceptor0, BufferedSource bufferedSource0, CacheRequest cacheRequest0, BufferedSink bufferedSink0) {
            }

            @Override  // okio.Source
            public void close() throws IOException {
            }

            @Override  // okio.Source
            public long read(Buffer buffer0, long v) throws IOException {
            }

            @Override  // okio.Source
            public Timeout timeout() {
            }
        }

    }

    private static Headers combine(Headers headers0, Headers headers1) {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }

    static boolean isContentSpecificHeader(String s) {
    }

    static boolean isEndToEnd(String s) {
    }

    private static Response stripBody(Response response0) {
    }
}

