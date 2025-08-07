package dji.thirdparty.okhttp3.internal.http2;

import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Protocol;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response.Builder;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.okhttp3.ResponseBody;
import dji.thirdparty.okhttp3.internal.connection.StreamAllocation;
import dji.thirdparty.okhttp3.internal.http.HttpCodec;
import java.io.IOException;
import java.util.List;
import okio.Buffer;
import okio.ByteString;
import okio.ForwardingSource;
import okio.Sink;
import okio.Source;

public final class Http2Codec implements HttpCodec {
    class StreamFinishingSource extends ForwardingSource {
        long bytesRead;
        boolean completed;

        StreamFinishingSource(Http2Codec http2Codec0, Source source0) {
        }

        @Override  // okio.ForwardingSource
        public void close() throws IOException {
        }

        private void endOfInput(IOException iOException0) {
        }

        @Override  // okio.ForwardingSource
        public long read(Buffer buffer0, long v) throws IOException {
            long v1;
            try {
                v1 = this.delegate().read(buffer0, v);
                if(v1 > 0L) {
                    this.bytesRead += v1;
                    return v1;
                }
            }
            catch(IOException iOException0) {
                this.endOfInput(iOException0);
                throw iOException0;
            }
            return v1;
        }
    }

    private static final ByteString CONNECTION;
    private static final ByteString ENCODING;
    private static final ByteString HOST;
    private static final List HTTP_2_SKIPPED_REQUEST_HEADERS;
    private static final List HTTP_2_SKIPPED_RESPONSE_HEADERS;
    private static final ByteString KEEP_ALIVE;
    private static final ByteString PROXY_CONNECTION;
    private static final ByteString TE;
    private static final ByteString TRANSFER_ENCODING;
    private static final ByteString UPGRADE;
    private final Chain chain;
    private final Http2Connection connection;
    private final Protocol protocol;
    private Http2Stream stream;
    final StreamAllocation streamAllocation;

    static {
    }

    public Http2Codec(OkHttpClient okHttpClient0, Chain interceptor$Chain0, StreamAllocation streamAllocation0, Http2Connection http2Connection0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public void cancel() {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public Sink createRequestBody(Request request0, long v) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public void finishRequest() throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public void flushRequest() throws IOException {
    }

    public static List http2HeadersList(Request request0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public ResponseBody openResponseBody(Response response0) throws IOException {
    }

    public static Builder readHttp2HeadersList(List list0, Protocol protocol0) throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public Builder readResponseHeaders(boolean z) throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.http.HttpCodec
    public void writeRequestHeaders(Request request0) throws IOException {
    }
}

