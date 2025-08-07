package okhttp3;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import okhttp3.internal.NamedRunnable;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.internal.platform.Platform;
import okio.AsyncTimeout;
import okio.Timeout;

final class RealCall implements Call {
    final class AsyncCall extends NamedRunnable {
        static final boolean $assertionsDisabled;
        private final Callback responseCallback;

        static {
        }

        AsyncCall(Callback callback0) {
            super("OkHttp %s", new Object[]{realCall0.redactedUrl()});
            this.responseCallback = callback0;
        }

        @Override  // okhttp3.internal.NamedRunnable
        public void execute() {
            Response response0;
            RealCall.this.timeout.enter();
            try {
                response0 = RealCall.this.getResponseWithInterceptorChain();
                goto label_7;
            }
            catch(IOException iOException0) {
                IOException iOException1 = iOException0;
                int v = 0;
                goto label_12;
            label_7:
                v = 1;
                try {
                    this.responseCallback.onResponse(RealCall.this, response0);
                }
                catch(IOException iOException1) {
                    try {
                    label_12:
                        IOException iOException2 = RealCall.this.timeoutExit(iOException1);
                        if(v == 0) {
                            this.responseCallback.onFailure(RealCall.this, iOException2);
                        }
                        else {
                            Platform.get().log(4, "Callback failure for " + RealCall.this.toLoggableString(), iOException2);
                        }
                    }
                    catch(Throwable throwable0) {
                        RealCall.this.client.dispatcher().finished(this);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    RealCall.this.client.dispatcher().finished(this);
                    throw throwable0;
                }
            }
            catch(Throwable throwable0) {
                RealCall.this.client.dispatcher().finished(this);
                throw throwable0;
            }
            RealCall.this.client.dispatcher().finished(this);
        }

        void executeOn(ExecutorService executorService0) {
        }

        RealCall get() {
        }

        String host() {
        }

        Request request() {
        }
    }

    final OkHttpClient client;
    private EventListener eventListener;
    private boolean executed;
    final boolean forWebSocket;
    final Request originalRequest;
    final RetryAndFollowUpInterceptor retryAndFollowUpInterceptor;
    final AsyncTimeout timeout;

    private RealCall(OkHttpClient okHttpClient0, Request request0, boolean z) {

        class okhttp3.RealCall.1 extends AsyncTimeout {
            okhttp3.RealCall.1(RealCall realCall0) {
            }

            @Override  // okio.AsyncTimeout
            public void timedOut() {
            }
        }

    }

    static EventListener access$000(RealCall realCall0) {
    }

    @Override  // okhttp3.Call
    public void cancel() {
    }

    private void captureCallStackTrace() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // okhttp3.Call
    public Call clone() {
    }

    public RealCall clone() {
    }

    @Override  // okhttp3.Call
    public void enqueue(Callback callback0) {
    }

    @Override  // okhttp3.Call
    public Response execute() throws IOException {
        Response response0;
        __monitor_enter(this);
        try {
            if(this.executed) {
                throw new IllegalStateException("Already Executed");
            }
            this.executed = true;
            __monitor_exit(this);
        }
        catch(Throwable throwable0) {
            goto label_19;
        }
        this.captureCallStackTrace();
        this.timeout.enter();
        try {
            this.client.dispatcher().executed(this);
            response0 = this.getResponseWithInterceptorChain();
        }
        catch(IOException iOException0) {
            throw this.timeoutExit(iOException0);
        }
        catch(Throwable throwable1) {
            this.client.dispatcher().finished(this);
            throw throwable1;
        }
        if(response0 != null) {
            this.client.dispatcher().finished(this);
            return response0;
        }
        try {
            throw new IOException("Canceled");
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable1) {
            this.client.dispatcher().finished(this);
            throw throwable1;
        }
        try {
            throw this.timeoutExit(iOException0);
        }
        catch(Throwable throwable1) {
        }
        this.client.dispatcher().finished(this);
        throw throwable1;
        try {
            throw new IllegalStateException("Already Executed");
        label_19:
            __monitor_exit(this);
        }
        catch(Throwable throwable0) {
            goto label_19;
        }
        throw throwable0;
    }

    Response getResponseWithInterceptorChain() throws IOException {
    }

    @Override  // okhttp3.Call
    public boolean isCanceled() {
    }

    @Override  // okhttp3.Call
    public boolean isExecuted() {
    }

    static RealCall newRealCall(OkHttpClient okHttpClient0, Request request0, boolean z) {
    }

    String redactedUrl() {
    }

    @Override  // okhttp3.Call
    public Request request() {
    }

    StreamAllocation streamAllocation() {
    }

    @Override  // okhttp3.Call
    public Timeout timeout() {
    }

    IOException timeoutExit(IOException iOException0) {
    }

    String toLoggableString() {
    }
}

