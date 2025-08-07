package dji.thirdparty.okhttp3.internal.http;

import dji.thirdparty.okhttp3.Address;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.okhttp3.Route;
import dji.thirdparty.okhttp3.internal.connection.StreamAllocation;
import java.io.IOException;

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
        return httpUrl0.isHttps() ? new Address(httpUrl0.host(), httpUrl0.port(), this.client.dns(), this.client.socketFactory(), this.client.sslSocketFactory(), this.client.hostnameVerifier(), this.client.certificatePinner(), this.client.proxyAuthenticator(), this.client.proxy(), this.client.protocols(), this.client.connectionSpecs(), this.client.proxySelector()) : new Address(httpUrl0.host(), httpUrl0.port(), this.client.dns(), this.client.socketFactory(), null, null, null, this.client.proxyAuthenticator(), this.client.proxy(), this.client.protocols(), this.client.connectionSpecs(), this.client.proxySelector());
    }

    private Request followUpRequest(Response response0, Route route0) throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor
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
    }
}

