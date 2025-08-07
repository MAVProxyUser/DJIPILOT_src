package okhttp3;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache.Editor;
import okhttp3.internal.cache.DiskLruCache.Snapshot;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.cache.InternalCache;
import okhttp3.internal.io.FileSystem;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Sink;
import okio.Source;

public final class Cache implements Closeable, Flushable {
    final class CacheRequestImpl implements CacheRequest {
        private Sink body;
        private Sink cacheOut;
        boolean done;
        private final Editor editor;

        CacheRequestImpl(Cache cache0, Editor diskLruCache$Editor0) {

            class okhttp3.Cache.CacheRequestImpl.1 extends ForwardingSink {
                final Editor val$editor;
                final Cache val$this$0;

                okhttp3.Cache.CacheRequestImpl.1(Sink sink0, Cache cache0, Editor diskLruCache$Editor0) {
                    CacheRequestImpl.this = cache$CacheRequestImpl0;
                    this.val$this$0 = cache0;
                    this.val$editor = diskLruCache$Editor0;
                    super(sink0);
                }

                @Override  // okio.ForwardingSink
                public void close() throws IOException {
                }
            }

        }

        @Override  // okhttp3.internal.cache.CacheRequest
        public void abort() {
            Cache cache0 = Cache.this;
            synchronized(cache0) {
                if(this.done) {
                    return;
                }
                this.done = true;
                ++Cache.this.writeAbortCount;
            }
            Util.closeQuietly(this.cacheOut);
            try {
                this.editor.abort();
            }
            catch(IOException unused_ex) {
            }
        }

        @Override  // okhttp3.internal.cache.CacheRequest
        public Sink body() {
        }
    }

    static class CacheResponseBody extends ResponseBody {
        private final BufferedSource bodySource;
        private final String contentLength;
        private final String contentType;
        final Snapshot snapshot;

        CacheResponseBody(Snapshot diskLruCache$Snapshot0, String s, String s1) {

            class okhttp3.Cache.CacheResponseBody.1 extends ForwardingSource {
                final Snapshot val$snapshot;

                okhttp3.Cache.CacheResponseBody.1(Source source0, Snapshot diskLruCache$Snapshot0) {
                    CacheResponseBody.this = cache$CacheResponseBody0;
                    this.val$snapshot = diskLruCache$Snapshot0;
                    super(source0);
                }

                @Override  // okio.ForwardingSource
                public void close() throws IOException {
                }
            }

        }

        @Override  // okhttp3.ResponseBody
        public long contentLength() {
        }

        @Override  // okhttp3.ResponseBody
        public MediaType contentType() {
        }

        @Override  // okhttp3.ResponseBody
        public BufferedSource source() {
        }
    }

    static final class Entry {
        private static final String RECEIVED_MILLIS;
        private static final String SENT_MILLIS;
        private final int code;
        private final Handshake handshake;
        private final String message;
        private final Protocol protocol;
        private final long receivedResponseMillis;
        private final String requestMethod;
        private final Headers responseHeaders;
        private final long sentRequestMillis;
        private final String url;
        private final Headers varyHeaders;

        static {
        }

        Entry(Response response0) {
        }

        Entry(Source source0) throws IOException {
        }

        private boolean isHttps() {
        }

        public boolean matches(Request request0, Response response0) {
        }

        private List readCertificateList(BufferedSource bufferedSource0) throws IOException {
        }

        public Response response(Snapshot diskLruCache$Snapshot0) {
        }

        private void writeCertList(BufferedSink bufferedSink0, List list0) throws IOException {
        }

        public void writeTo(Editor diskLruCache$Editor0) throws IOException {
        }
    }

    private static final int ENTRY_BODY;
    private static final int ENTRY_COUNT;
    private static final int ENTRY_METADATA;
    private static final int VERSION;
    final DiskLruCache cache;
    private int hitCount;
    final InternalCache internalCache;
    private int networkCount;
    private int requestCount;
    int writeAbortCount;
    int writeSuccessCount;

    public Cache(File file0, long v) {
        this(file0, v, FileSystem.SYSTEM);
    }

    Cache(File file0, long v, FileSystem fileSystem0) {
    }

    private void abortQuietly(Editor diskLruCache$Editor0) {
    }

    @Override
    public void close() throws IOException {
    }

    public void delete() throws IOException {
    }

    public File directory() {
    }

    public void evictAll() throws IOException {
        this.cache.evictAll();
    }

    @Override
    public void flush() throws IOException {
    }

    Response get(Request request0) {
    }

    public int hitCount() {
    }

    public void initialize() throws IOException {
    }

    public boolean isClosed() {
    }

    public static String key(HttpUrl httpUrl0) {
        return ByteString.encodeUtf8(httpUrl0.toString()).md5().hex();
    }

    public long maxSize() {
    }

    public int networkCount() {
    }

    CacheRequest put(Response response0) {
    }

    static int readInt(BufferedSource bufferedSource0) throws IOException {
    }

    void remove(Request request0) throws IOException {
        this.cache.remove(Cache.key(request0.url()));
    }

    public int requestCount() {
    }

    public long size() throws IOException {
    }

    void trackConditionalCacheHit() {
    }

    void trackResponse(CacheStrategy cacheStrategy0) {
    }

    void update(Response response0, Response response1) {
    }

    public Iterator urls() throws IOException {

        class okhttp3.Cache.2 implements Iterator {
            boolean canRemove;
            final Iterator delegate;
            String nextUrl;

            okhttp3.Cache.2(Cache cache0) throws IOException {
            }

            @Override
            public boolean hasNext() {
            }

            @Override
            public Object next() {
            }

            public String next() {
            }

            @Override
            public void remove() {
            }
        }

    }

    public int writeAbortCount() {
    }

    public int writeSuccessCount() {
    }

    class okhttp3.Cache.1 implements InternalCache {
        okhttp3.Cache.1(Cache cache0) {
        }

        @Override  // okhttp3.internal.cache.InternalCache
        public Response get(Request request0) throws IOException {
        }

        @Override  // okhttp3.internal.cache.InternalCache
        public CacheRequest put(Response response0) throws IOException {
        }

        @Override  // okhttp3.internal.cache.InternalCache
        public void remove(Request request0) throws IOException {
        }

        @Override  // okhttp3.internal.cache.InternalCache
        public void trackConditionalCacheHit() {
        }

        @Override  // okhttp3.internal.cache.InternalCache
        public void trackResponse(CacheStrategy cacheStrategy0) {
            Cache.this.trackResponse(cacheStrategy0);
        }

        @Override  // okhttp3.internal.cache.InternalCache
        public void update(Response response0, Response response1) {
        }
    }

}

