package dji.thirdparty.okhttp3.internal.http;

import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Connection;
import dji.thirdparty.okhttp3.EventListener;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.okhttp3.internal.Util;
import dji.thirdparty.okhttp3.internal.connection.RealConnection;
import dji.thirdparty.okhttp3.internal.connection.StreamAllocation;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class RealInterceptorChain implements Chain {
    private final Call call;
    private int calls;
    private final int connectTimeout;
    private final RealConnection connection;
    private final EventListener eventListener;
    private final HttpCodec httpCodec;
    private final int index;
    private final List interceptors;
    private final int readTimeout;
    private final Request request;
    private final StreamAllocation streamAllocation;
    private final int writeTimeout;

    public RealInterceptorChain(List list0, StreamAllocation streamAllocation0, HttpCodec httpCodec0, RealConnection realConnection0, int v, Request request0, Call call0, EventListener eventListener0, int v1, int v2, int v3) {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor$Chain
    public Call call() {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor$Chain
    public int connectTimeoutMillis() {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor$Chain
    public Connection connection() {
    }

    public EventListener eventListener() {
    }

    public HttpCodec httpStream() {
        return this.httpCodec;
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor$Chain
    public Response proceed(Request request0) throws IOException {
    }

    public Response proceed(Request request0, StreamAllocation streamAllocation0, HttpCodec httpCodec0, RealConnection realConnection0) throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor$Chain
    public int readTimeoutMillis() {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor$Chain
    public Request request() {
        return this.request;
    }

    public StreamAllocation streamAllocation() {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor$Chain
    public Chain withConnectTimeout(int v, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor$Chain
    public Chain withReadTimeout(int v, TimeUnit timeUnit0) {
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor$Chain
    public Chain withWriteTimeout(int v, TimeUnit timeUnit0) {
        int v1 = Util.checkDuration("timeout", ((long)v), timeUnit0);
        return new RealInterceptorChain(this.interceptors, this.streamAllocation, this.httpCodec, this.connection, this.index, this.request, this.call, this.eventListener, this.connectTimeout, this.readTimeout, v1);
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor$Chain
    public int writeTimeoutMillis() {
    }
}

