package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.NamedRunnable;
import dji.thirdparty.okhttp3.internal.connection.StreamAllocation;
import dji.thirdparty.okhttp3.internal.http.RetryAndFollowUpInterceptor;
import java.io.IOException;

final class RealCall implements Call {
    final class AsyncCall extends NamedRunnable {
        private final Callback responseCallback;

        AsyncCall(RealCall realCall0, Callback callback0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
        public void execute() {
        }

        RealCall get() {
        }

        String host() {
        }

        Request request() {
            return RealCall.this.originalRequest;
        }
    }

    final OkHttpClient client;
    private EventListener eventListener;
    private boolean executed;
    final boolean forWebSocket;
    final Request originalRequest;
    final RetryAndFollowUpInterceptor retryAndFollowUpInterceptor;

    private RealCall(OkHttpClient okHttpClient0, Request request0, boolean z) {
    }

    static EventListener access$000(RealCall realCall0) {
    }

    @Override  // dji.thirdparty.okhttp3.Call
    public void cancel() {
    }

    private void captureCallStackTrace() {
    }

    @Override  // dji.thirdparty.okhttp3.Call
    public Call clone() {
    }

    public RealCall clone() {
        return RealCall.newRealCall(this.client, this.originalRequest, this.forWebSocket);
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // dji.thirdparty.okhttp3.Call
    public void enqueue(Callback callback0) {
    }

    @Override  // dji.thirdparty.okhttp3.Call
    public Response execute() throws IOException {
    }

    Response getResponseWithInterceptorChain() throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.Call
    public boolean isCanceled() {
    }

    @Override  // dji.thirdparty.okhttp3.Call
    public boolean isExecuted() {
    }

    static RealCall newRealCall(OkHttpClient okHttpClient0, Request request0, boolean z) {
    }

    String redactedUrl() {
    }

    @Override  // dji.thirdparty.okhttp3.Call
    public Request request() {
        return this.originalRequest;
    }

    StreamAllocation streamAllocation() {
    }

    String toLoggableString() {
    }
}

