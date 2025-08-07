package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.Util;
import dji.thirdparty.okhttp3.internal.cache.CacheRequest;
import dji.thirdparty.okhttp3.internal.cache.CacheStrategy;
import dji.thirdparty.okhttp3.internal.cache.DiskLruCache.Editor;
import dji.thirdparty.okhttp3.internal.cache.DiskLruCache.Snapshot;
import dji.thirdparty.okhttp3.internal.cache.DiskLruCache;
import dji.thirdparty.okhttp3.internal.cache.InternalCache;
import dji.thirdparty.okhttp3.internal.http.HttpHeaders;
import dji.thirdparty.okhttp3.internal.http.HttpMethod;
import dji.thirdparty.okhttp3.internal.http.StatusLine;
import dji.thirdparty.okhttp3.internal.io.FileSystem;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.annotation.Nullable;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

public final class Cache implements Closeable, Flushable {
    final class CacheRequestImpl implements CacheRequest {
        private Sink body;
        private Sink cacheOut;
        boolean done;
        private final Editor editor;

        CacheRequestImpl(Cache cache0, Editor diskLruCache$Editor0) {

            class dji.thirdparty.okhttp3.Cache.CacheRequestImpl.1 extends ForwardingSink {
                final Editor val$editor;
                final Cache val$this$0;

                dji.thirdparty.okhttp3.Cache.CacheRequestImpl.1(CacheRequestImpl cache$CacheRequestImpl0, Sink sink0, Cache cache0, Editor diskLruCache$Editor0) {
                }

                @Override  // okio.ForwardingSink
                public void close() throws IOException {
                }
            }

        }

        @Override  // dji.thirdparty.okhttp3.internal.cache.CacheRequest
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

        @Override  // dji.thirdparty.okhttp3.internal.cache.CacheRequest
        public Sink body() {
        }
    }

    static class CacheResponseBody extends ResponseBody {
        private final BufferedSource bodySource;
        private final String contentLength;
        private final String contentType;
        final Snapshot snapshot;

        CacheResponseBody(Snapshot diskLruCache$Snapshot0, String s, String s1) {

            class dji.thirdparty.okhttp3.Cache.CacheResponseBody.1 extends ForwardingSource {
                final Snapshot val$snapshot;

                dji.thirdparty.okhttp3.Cache.CacheResponseBody.1(CacheResponseBody cache$CacheResponseBody0, Source source0, Snapshot diskLruCache$Snapshot0) {
                }

                @Override  // okio.ForwardingSource
                public void close() throws IOException {
                    this.val$snapshot.close();
                    super.close();
                }
            }

        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public long contentLength() {
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
        public MediaType contentType() {
        }

        @Override  // dji.thirdparty.okhttp3.ResponseBody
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
            Entry.SENT_MILLIS = "OkHttp-Sent-Millis";
            Entry.RECEIVED_MILLIS = "OkHttp-Received-Millis";
        }

        Entry(Response response0) {
        }

        Entry(Source source0) throws IOException {
        }

        private boolean isHttps() {
            return this.url.startsWith("https://");
        }

        public boolean matches(Request request0, Response response0) {
        }

        private List readCertificateList(BufferedSource bufferedSource0) throws IOException {
        }

        public Response response(Snapshot diskLruCache$Snapshot0) {
        }

        private void writeCertList(BufferedSink bufferedSink0, List list0) throws IOException {
            int v;
            try {
                bufferedSink0.writeDecimalLong(((long)list0.size())).writeByte(10);
                v = 0;
                int v1 = list0.size();
                while(true) {
                label_3:
                    if(v >= v1) {
                        return;
                    }
                    bufferedSink0.writeUtf8(ByteString.of(((Certificate)list0.get(v)).getEncoded()).base64()).writeByte(10);
                    break;
                }
            }
            catch(CertificateEncodingException certificateEncodingException0) {
                throw new IOException(certificateEncodingException0.getMessage());
            }
            ++v;
            goto label_3;
        }

        public void writeTo(Editor diskLruCache$Editor0) throws IOException {
            BufferedSink bufferedSink0 = Okio.buffer(diskLruCache$Editor0.newSink(0));
            bufferedSink0.writeUtf8(this.url).writeByte(10);
            bufferedSink0.writeUtf8(this.requestMethod).writeByte(10);
            bufferedSink0.writeDecimalLong(((long)this.varyHeaders.size())).writeByte(10);
            int v1 = this.varyHeaders.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                bufferedSink0.writeUtf8(this.varyHeaders.name(v2)).writeUtf8(": ").writeUtf8(this.varyHeaders.value(v2)).writeByte(10);
            }
            bufferedSink0.writeUtf8(new StatusLine(this.protocol, this.code, this.message).toString()).writeByte(10);
            bufferedSink0.writeDecimalLong(((long)(this.responseHeaders.size() + 2))).writeByte(10);
            int v3 = this.responseHeaders.size();
            for(int v = 0; v < v3; ++v) {
                bufferedSink0.writeUtf8(this.responseHeaders.name(v)).writeUtf8(": ").writeUtf8(this.responseHeaders.value(v)).writeByte(10);
            }
            bufferedSink0.writeUtf8(Entry.SENT_MILLIS).writeUtf8(": ").writeDecimalLong(this.sentRequestMillis).writeByte(10);
            bufferedSink0.writeUtf8(Entry.RECEIVED_MILLIS).writeUtf8(": ").writeDecimalLong(this.receivedResponseMillis).writeByte(10);
            if(this.isHttps()) {
                bufferedSink0.writeByte(10);
                bufferedSink0.writeUtf8(this.handshake.cipherSuite().javaName()).writeByte(10);
                this.writeCertList(bufferedSink0, this.handshake.peerCertificates());
                this.writeCertList(bufferedSink0, this.handshake.localCertificates());
                bufferedSink0.writeUtf8(this.handshake.tlsVersion().javaName()).writeByte(10);
            }
            bufferedSink0.close();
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
    }

    public long maxSize() {
    }

    public int networkCount() {
    }

    @Nullable
    CacheRequest put(Response response0) {
        Editor diskLruCache$Editor0;
        String s = response0.request().method();
        if(HttpMethod.invalidatesCache(response0.request().method())) {
            try {
                this.remove(response0.request());
            }
            catch(IOException unused_ex) {
            }
            return null;
        }
        if(!s.equals("GET")) {
            return null;
        }
        if(HttpHeaders.hasVaryAll(response0)) {
            return null;
        }
        Entry cache$Entry0 = new Entry(response0);
        try {
            diskLruCache$Editor0 = this.cache.edit(Cache.key(response0.request().url()));
        }
        catch(IOException unused_ex) {
            diskLruCache$Editor0 = null;
            this.abortQuietly(diskLruCache$Editor0);
            return null;
        }
        if(diskLruCache$Editor0 == null) {
            return null;
        }
        try {
            cache$Entry0.writeTo(diskLruCache$Editor0);
            return new CacheRequestImpl(this, diskLruCache$Editor0);
        }
        catch(IOException unused_ex) {
            this.abortQuietly(diskLruCache$Editor0);
            return null;
        }
    }

    static int readInt(BufferedSource bufferedSource0) throws IOException {
    }

    void remove(Request request0) throws IOException {
    }

    public int requestCount() {
    }

    public long size() throws IOException {
    }

    void trackConditionalCacheHit() {
        __monitor_enter(this);
        ++this.hitCount;
        __monitor_exit(this);
    }

    void trackResponse(CacheStrategy cacheStrategy0) {
        __monitor_enter(this);
        ++this.requestCount;
        if(cacheStrategy0.networkRequest != null) {
            ++this.networkCount;
        }
        else if(cacheStrategy0.cacheResponse != null) {
            ++this.hitCount;
        }
        __monitor_exit(this);
    }

    void update(Response response0, Response response1) {
    }

    public Iterator urls() throws IOException {
        return new Iterator() {
            boolean canRemove;
            final Iterator delegate;
            String nextUrl;

            @Override
            public boolean hasNext() {
            }

            @Override
            public Object next() {
            }

            public String next() {
                if(this.hasNext()) {
                    String s = this.nextUrl;
                    this.nextUrl = null;
                    this.canRemove = true;
                    return s;
                }
                throw new NoSuchElementException();
            }

            @Override
            public void remove() {
            }
        };
    }

    public int writeAbortCount() {
    }

    public int writeSuccessCount() {
    }

    class dji.thirdparty.okhttp3.Cache.1 implements InternalCache {
        dji.thirdparty.okhttp3.Cache.1(Cache cache0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.cache.InternalCache
        public Response get(Request request0) throws IOException {
        }

        @Override  // dji.thirdparty.okhttp3.internal.cache.InternalCache
        public CacheRequest put(Response response0) throws IOException {
            return Cache.this.put(response0);
        }

        @Override  // dji.thirdparty.okhttp3.internal.cache.InternalCache
        public void remove(Request request0) throws IOException {
        }

        @Override  // dji.thirdparty.okhttp3.internal.cache.InternalCache
        public void trackConditionalCacheHit() {
        }

        @Override  // dji.thirdparty.okhttp3.internal.cache.InternalCache
        public void trackResponse(CacheStrategy cacheStrategy0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.cache.InternalCache
        public void update(Response response0, Response response1) {
        }
    }

}

