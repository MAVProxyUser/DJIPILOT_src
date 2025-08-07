package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import okhttp3.Headers;
import okhttp3.Interceptor.Chain;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response.Builder;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.http.HttpCodec;
import okio.Buffer;
import okio.ForwardingSource;
import okio.Sink;
import okio.Source;

public final class Http2Codec implements HttpCodec {
    class StreamFinishingSource extends ForwardingSource {
        long bytesRead;
        boolean completed;

        StreamFinishingSource(Source source0) {
            super(source0);
            this.completed = false;
            this.bytesRead = 0L;
        }

        @Override  // okio.ForwardingSource
        public void close() throws IOException {
        }

        private void endOfInput(IOException iOException0) {
        }

        @Override  // okio.ForwardingSource
        public long read(Buffer buffer0, long v) throws IOException {
        }
    }

    private static final String CONNECTION;
    private static final String ENCODING;
    private static final String HOST;
    private static final List HTTP_2_SKIPPED_REQUEST_HEADERS;
    private static final List HTTP_2_SKIPPED_RESPONSE_HEADERS;
    private static final String KEEP_ALIVE;
    private static final String PROXY_CONNECTION;
    private static final String TE;
    private static final String TRANSFER_ENCODING;
    private static final String UPGRADE;
    private final Chain chain;
    private final Http2Connection connection;
    private final Protocol protocol;
    private Http2Stream stream;
    final StreamAllocation streamAllocation;

    static {
    }

    public Http2Codec(OkHttpClient okHttpClient0, Chain interceptor$Chain0, StreamAllocation streamAllocation0, Http2Connection http2Connection0) {
        this.chain = interceptor$Chain0;
        this.streamAllocation = streamAllocation0;
        this.connection = http2Connection0;
        this.protocol = okHttpClient0.protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE) ? Protocol.H2_PRIOR_KNOWLEDGE : Protocol.HTTP_2;
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public void cancel() {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public Sink createRequestBody(Request request0, long v) {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public void finishRequest() throws IOException {
        this.stream.getSink().close();
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public void flushRequest() throws IOException {
        this.connection.flush();
    }

    public static List http2HeadersList(Request request0) {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public ResponseBody openResponseBody(Response response0) throws IOException {
    }

    public static Builder readHttp2HeadersList(Headers headers0, Protocol protocol0) throws IOException {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public Builder readResponseHeaders(boolean z) throws IOException {
    }

    @Override  // okhttp3.internal.http.HttpCodec
    public void writeRequestHeaders(Request request0) throws IOException {
    }
}

