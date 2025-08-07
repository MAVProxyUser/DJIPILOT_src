package okhttp3.internal.http1;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response.Builder;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.http.HttpCodec;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Source;
import okio.Timeout;

public final class Http1Codec implements HttpCodec {
    abstract class AbstractSource implements Source {
        protected long bytesRead;
        protected boolean closed;
        protected final ForwardingTimeout timeout;

        private AbstractSource(Http1Codec http1Codec0) {
        }

        AbstractSource(Http1Codec http1Codec0, okhttp3.internal.http1.Http1Codec.1 http1Codec$10) {
        }

        protected final void endOfInput(boolean z, IOException iOException0) throws IOException {
        }

        @Override  // okio.Source
        public long read(Buffer buffer0, long v) throws IOException {
        }

        @Override  // okio.Source
        public Timeout timeout() {
        }
    }

    final class ChunkedSink implements Sink {
        private boolean closed;
        private final ForwardingTimeout timeout;

        ChunkedSink() {
            this.timeout = new ForwardingTimeout(Http1Codec.this.sink.timeout());
        }

        @Override  // okio.Sink
        public void close() throws IOException {
        }

        @Override  // okio.Sink
        public void flush() throws IOException {
        }

        @Override  // okio.Sink
        public Timeout timeout() {
        }

        @Override  // okio.Sink
        public void write(Buffer buffer0, long v) throws IOException {
        }
    }

    class ChunkedSource extends AbstractSource {
        private static final long NO_CHUNK_YET;
        private long bytesRemainingInChunk;
        private boolean hasMoreChunks;
        private final HttpUrl url;

        ChunkedSource(Http1Codec http1Codec0, HttpUrl httpUrl0) {
        }

        @Override  // okio.Source
        public void close() throws IOException {
        }

        @Override  // okhttp3.internal.http1.Http1Codec$AbstractSource
        public long read(Buffer buffer0, long v) throws IOException {
            if(v >= 0L) {
                if(!this.closed) {
                    if(!this.hasMoreChunks) {
                        return -1L;
                    }
                    if(this.bytesRemainingInChunk == 0L || this.bytesRemainingInChunk == -1L) {
                        this.readChunkSize();
                        if(this.hasMoreChunks) {
                            goto label_8;
                        }
                        return -1L;
                    }
                label_8:
                    long v1 = super.read(buffer0, Math.min(v, this.bytesRemainingInChunk));
                    if(v1 != -1L) {
                        this.bytesRemainingInChunk -= v1;
                        return v1;
                    }
                    ProtocolException protocolException0 = new ProtocolException("unexpected end of stream");
                    this.endOfInput(false, protocolException0);
                    throw protocolException0;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException("byteCount < 0: " + v);
        }

        private void readChunkSize() throws IOException {
        }
    }

    final class FixedLengthSink implements Sink {
        private long bytesRemaining;
        private boolean closed;
        private final ForwardingTimeout timeout;

        FixedLengthSink(Http1Codec http1Codec0, long v) {
        }

        @Override  // okio.Sink
        public void close() throws IOException {
        }

        @Override  // okio.Sink
        public void flush() throws IOException {
            if(this.closed) {
                return;
            }
            Http1Codec.this.sink.flush();
        }

        @Override  // okio.Sink
        public Timeout timeout() {
        }

        @Override  // okio.Sink
        public void write(Buffer buffer0, long v) throws IOException {
        }
    }

    class FixedLengthSource extends AbstractSource {
        private long bytesRemaining;

        FixedLengthSource(long v) throws IOException {
            super(http1Codec0, null);
            this.bytesRemaining = v;
            if(this.bytesRemaining == 0L) {
                this.endOfInput(true, null);
            }
        }

        @Override  // okio.Source
        public void close() throws IOException {
            if(this.closed) {
                return;
            }
            if(this.bytesRemaining != 0L && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.endOfInput(false, null);
            }
            this.closed = true;
        }

        @Override  // okhttp3.internal.http1.Http1Codec$AbstractSource
        public long read(Buffer buffer0, long v) throws IOException {
        }
    }

    class UnknownLengthSource extends AbstractSource {
        private boolean inputExhausted;

        UnknownLengthSource(Http1Codec http1Codec0) {
        }

        @Override  // okio.Source
        public void close() throws IOException {
            if(this.closed) {
                return;
            }
            if(!this.inputExhausted) {
                this.endOfInput(false, null);
            }
            this.closed = true;
        }

        @Override  // okhttp3.internal.http1.Http1Codec$AbstractSource
        public long read(Buffer buffer0, long v) throws IOException {
        }
    }

    private static final int HEADER_LIMIT;
    private static final int STATE_CLOSED;
    private static final int STATE_IDLE;
    private static final int STATE_OPEN_REQUEST_BODY;
    private static final int STATE_OPEN_RESPONSE_BODY;
    private static final int STATE_READING_RESPONSE_BODY;
    private static final int STATE_READ_RESPONSE_HEADERS;
    private static final int STATE_WRITING_REQUEST_BODY;
    final OkHttpClient client;
    private long headerLimit;
    final BufferedSink sink;
    final BufferedSource source;
    int state;
    final StreamAllocation streamAllocation;

    public Http1Codec(OkHttpClient okHttpClient0, StreamAllocation streamAllocation0, BufferedSource bufferedSource0, BufferedSink bufferedSink0) {
        this.state = 0;
        this.headerLimit = 0x40000L;
        this.client = okHttpClient0;
        this.streamAllocation = streamAllocation0;
        this.source = bufferedSource0;
        this.sink = bufferedSink0;
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public void cancel() {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public Sink createRequestBody(Request request0, long v) {
    }

    void detachTimeout(ForwardingTimeout forwardingTimeout0) {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public void finishRequest() throws IOException {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public void flushRequest() throws IOException {
    }

    public boolean isClosed() {
    }

    public Sink newChunkedSink() {
    }

    public Source newChunkedSource(HttpUrl httpUrl0) throws IOException {
        if(this.state == 4) {
            this.state = 5;
            return new ChunkedSource(this, httpUrl0);
        }
        throw new IllegalStateException("state: " + this.state);
    }

    public Sink newFixedLengthSink(long v) {
        if(this.state == 1) {
            this.state = 2;
            return new FixedLengthSink(this, v);
        }
        throw new IllegalStateException("state: " + this.state);
    }

    public Source newFixedLengthSource(long v) throws IOException {
    }

    public Source newUnknownLengthSource() throws IOException {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public ResponseBody openResponseBody(Response response0) throws IOException {
    }

    private String readHeaderLine() throws IOException {
    }

    public Headers readHeaders() throws IOException {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public Builder readResponseHeaders(boolean z) throws IOException {
    }

    public void writeRequest(Headers headers0, String s) throws IOException {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public void writeRequestHeaders(Request request0) throws IOException {
    }

    class okhttp3.internal.http1.Http1Codec.1 {
    }

}

