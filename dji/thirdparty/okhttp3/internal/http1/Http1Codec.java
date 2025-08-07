package dji.thirdparty.okhttp3.internal.http1;

import dji.thirdparty.okhttp3.Headers;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response.Builder;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.okhttp3.ResponseBody;
import dji.thirdparty.okhttp3.internal.Util;
import dji.thirdparty.okhttp3.internal.connection.StreamAllocation;
import dji.thirdparty.okhttp3.internal.http.HttpCodec;
import dji.thirdparty.okhttp3.internal.http.RequestLine;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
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

        AbstractSource(Http1Codec http1Codec0, dji.thirdparty.okhttp3.internal.http1.Http1Codec.1 http1Codec$10) {
        }

        protected final void endOfInput(boolean z, IOException iOException0) throws IOException {
            switch(Http1Codec.this.state) {
                case 5: {
                    Http1Codec.this.detachTimeout(this.timeout);
                    Http1Codec.this.state = 6;
                    if(Http1Codec.this.streamAllocation != null) {
                        Http1Codec.this.streamAllocation.streamFinished(((boolean)(((int)z) ^ 1)), Http1Codec.this, this.bytesRead, iOException0);
                    }
                    return;
                }
                case 6: {
                    return;
                }
                default: {
                    throw new IllegalStateException("state: " + Http1Codec.this.state);
                }
            }
        }

        @Override  // okio.Source
        public long read(Buffer buffer0, long v) throws IOException {
            long v1;
            try {
                v1 = Http1Codec.this.source.read(buffer0, v);
                if(v1 > 0L) {
                    this.bytesRead += v1;
                    return v1;
                }
            }
            catch(IOException iOException0) {
                this.endOfInput(false, iOException0);
                throw iOException0;
            }
            return v1;
        }

        @Override  // okio.Source
        public Timeout timeout() {
        }
    }

    final class ChunkedSink implements Sink {
        private boolean closed;
        private final ForwardingTimeout timeout;

        ChunkedSink(Http1Codec http1Codec0) {
        }

        @Override  // okio.Sink
        public void close() throws IOException {
        }

        @Override  // okio.Sink
        public void flush() throws IOException {
        }

        @Override  // okio.Sink
        public Timeout timeout() {
            return this.timeout;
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

        ChunkedSource(HttpUrl httpUrl0) {
            super(http1Codec0, null);
            this.bytesRemainingInChunk = -1L;
            this.hasMoreChunks = true;
            this.url = httpUrl0;
        }

        @Override  // okio.Source
        public void close() throws IOException {
            if(this.closed) {
                return;
            }
            if((this.hasMoreChunks) && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.endOfInput(false, null);
            }
            this.closed = true;
        }

        @Override  // dji.thirdparty.okhttp3.internal.http1.Http1Codec$AbstractSource
        public long read(Buffer buffer0, long v) throws IOException {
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
            if(this.closed) {
                return;
            }
            this.closed = true;
            if(this.bytesRemaining <= 0L) {
                Http1Codec.this.detachTimeout(this.timeout);
                Http1Codec.this.state = 3;
                return;
            }
            throw new ProtocolException("unexpected end of stream");
        }

        @Override  // okio.Sink
        public void flush() throws IOException {
        }

        @Override  // okio.Sink
        public Timeout timeout() {
        }

        @Override  // okio.Sink
        public void write(Buffer buffer0, long v) throws IOException {
            if(!this.closed) {
                Util.checkOffsetAndCount(buffer0.size(), 0L, v);
                if(v <= this.bytesRemaining) {
                    Http1Codec.this.sink.write(buffer0, v);
                    this.bytesRemaining -= v;
                    return;
                }
                throw new ProtocolException("expected " + this.bytesRemaining + " bytes but received " + v);
            }
            throw new IllegalStateException("closed");
        }
    }

    class FixedLengthSource extends AbstractSource {
        private long bytesRemaining;

        FixedLengthSource(Http1Codec http1Codec0, long v) throws IOException {
        }

        @Override  // okio.Source
        public void close() throws IOException {
        }

        @Override  // dji.thirdparty.okhttp3.internal.http1.Http1Codec$AbstractSource
        public long read(Buffer buffer0, long v) throws IOException {
        }
    }

    class UnknownLengthSource extends AbstractSource {
        private boolean inputExhausted;

        UnknownLengthSource() {
            super(http1Codec0, null);
        }

        @Override  // okio.Source
        public void close() throws IOException {
        }

        @Override  // dji.thirdparty.okhttp3.internal.http1.Http1Codec$AbstractSource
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
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public void cancel() {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public Sink createRequestBody(Request request0, long v) {
    }

    void detachTimeout(ForwardingTimeout forwardingTimeout0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public void finishRequest() throws IOException {
        this.sink.flush();
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public void flushRequest() throws IOException {
    }

    public boolean isClosed() {
        return this.state == 6;
    }

    public Sink newChunkedSink() {
    }

    public Source newChunkedSource(HttpUrl httpUrl0) throws IOException {
    }

    public Sink newFixedLengthSink(long v) {
    }

    public Source newFixedLengthSource(long v) throws IOException {
    }

    public Source newUnknownLengthSource() throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public ResponseBody openResponseBody(Response response0) throws IOException {
    }

    private String readHeaderLine() throws IOException {
    }

    public Headers readHeaders() throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public Builder readResponseHeaders(boolean z) throws IOException {
    }

    public void writeRequest(Headers headers0, String s) throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public void writeRequestHeaders(Request request0) throws IOException {
        this.writeRequest(request0.headers(), RequestLine.get(request0, this.streamAllocation.connection().route().proxy().type()));
    }

    class dji.thirdparty.okhttp3.internal.http1.Http1Codec.1 {
    }

}

