package dji.thirdparty.okhttp3.internal.http;

import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

public final class CallServerInterceptor implements Interceptor {
    static final class CountingSink extends ForwardingSink {
        long successfulCount;

        CountingSink(Sink sink0) {
            super(sink0);
        }

        @Override  // okio.ForwardingSink
        public void write(Buffer buffer0, long v) throws IOException {
        }
    }

    private final boolean forWebSocket;

    public CallServerInterceptor(boolean z) {
        this.forWebSocket = z;
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }
}

