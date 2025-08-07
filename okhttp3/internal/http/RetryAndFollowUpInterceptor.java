package okhttp3.internal.http;

import java.io.IOException;
import okhttp3.Address;
import okhttp3.HttpUrl;
import okhttp3.Interceptor.Chain;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.connection.StreamAllocation;

public final class RetryAndFollowUpInterceptor implements Interceptor {
    private static final int MAX_FOLLOW_UPS;
    private Object callStackTrace;
    private volatile boolean canceled;
    private final OkHttpClient client;
    private final boolean forWebSocket;
    private volatile StreamAllocation streamAllocation;

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient0, boolean z) {
    }

    public void cancel() {
    }

    private Address createAddress(HttpUrl httpUrl0) {
    }

    private Request followUpRequest(Response response0, Route route0) throws IOException {
    }

    @Override  // okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }

    public boolean isCanceled() {
    }

    private boolean isRecoverable(IOException iOException0, boolean z) {
    }

    private boolean recover(IOException iOException0, StreamAllocation streamAllocation0, boolean z, Request request0) {
    }

    private int retryAfter(Response response0, int v) {
    }

    private boolean sameConnection(Response response0, HttpUrl httpUrl0) {
    }

    public void setCallStackTrace(Object object0) {
    }

    public StreamAllocation streamAllocation() {
        return this.streamAllocation;
    }
}

