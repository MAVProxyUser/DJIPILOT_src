package okhttp3.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.Interceptor.Chain;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response.Builder;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.StreamAllocation;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

public final class CallServerInterceptor implements Interceptor {
    static final class CountingSink extends ForwardingSink {
        long successfulCount;

        CountingSink(Sink sink0) {
        }

        @Override  // okio.ForwardingSink
        public void write(Buffer buffer0, long v) throws IOException {
        }
    }

    private final boolean forWebSocket;

    public CallServerInterceptor(boolean z) {
    }

    @Override  // okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
        HttpCodec httpCodec0 = ((RealInterceptorChain)interceptor$Chain0).httpStream();
        StreamAllocation streamAllocation0 = ((RealInterceptorChain)interceptor$Chain0).streamAllocation();
        RealConnection realConnection0 = (RealConnection)((RealInterceptorChain)interceptor$Chain0).connection();
        Request request0 = ((RealInterceptorChain)interceptor$Chain0).request();
        long v = System.currentTimeMillis();
        httpCodec0.writeRequestHeaders(request0);
        Builder response$Builder0 = null;
        if((HttpMethod.permitsRequestBody(request0.method())) && request0.body() != null) {
            if("100-continue".equalsIgnoreCase(request0.header("Expect"))) {
                httpCodec0.flushRequest();
                response$Builder0 = httpCodec0.readResponseHeaders(true);
            }
            if(response$Builder0 == null) {
                BufferedSink bufferedSink0 = Okio.buffer(new CountingSink(httpCodec0.createRequestBody(request0, request0.body().contentLength())));
                request0.body().writeTo(bufferedSink0);
                bufferedSink0.close();
            }
            else if(!realConnection0.isMultiplexed()) {
                streamAllocation0.noNewStreams();
            }
        }
        httpCodec0.finishRequest();
        if(response$Builder0 == null) {
            response$Builder0 = httpCodec0.readResponseHeaders(false);
        }
        Response response0 = response$Builder0.request(request0).handshake(streamAllocation0.connection().handshake()).sentRequestAtMillis(v).receivedResponseAtMillis(System.currentTimeMillis()).build();
        int v1 = response0.code();
        if(v1 == 100) {
            response0 = httpCodec0.readResponseHeaders(false).request(request0).handshake(streamAllocation0.connection().handshake()).sentRequestAtMillis(v).receivedResponseAtMillis(System.currentTimeMillis()).build();
            v1 = response0.code();
        }
        Response response1 = !this.forWebSocket || v1 != 101 ? response0.newBuilder().body(httpCodec0.openResponseBody(response0)).build() : response0.newBuilder().body(Util.EMPTY_RESPONSE).build();
        if(("close".equalsIgnoreCase(response1.request().header("Connection"))) || ("close".equalsIgnoreCase(response1.header("Connection")))) {
            streamAllocation0.noNewStreams();
        }
        switch(v1) {
            case 204: 
            case 205: {
                break;
            }
            default: {
                return response1;
            }
        }
        if(response1.body().contentLength() <= 0L) {
            return response1;
        }
        throw new ProtocolException("HTTP " + v1 + " had non-zero Content-Length: " + response1.body().contentLength());
    }
}

