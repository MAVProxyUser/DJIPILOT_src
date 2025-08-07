package okhttp3.internal.http;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Interceptor.Chain;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.StreamAllocation;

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

    @Override  // okhttp3.Interceptor$Chain
    public Call call() {
    }

    @Override  // okhttp3.Interceptor$Chain
    public int connectTimeoutMillis() {
    }

    @Override  // okhttp3.Interceptor$Chain
    public Connection connection() {
    }

    public EventListener eventListener() {
        return this.eventListener;
    }

    public HttpCodec httpStream() {
    }

    @Override  // okhttp3.Interceptor$Chain
    public Response proceed(Request request0) throws IOException {
    }

    public Response proceed(Request request0, StreamAllocation streamAllocation0, HttpCodec httpCodec0, RealConnection realConnection0) throws IOException {
    }

    @Override  // okhttp3.Interceptor$Chain
    public int readTimeoutMillis() {
    }

    @Override  // okhttp3.Interceptor$Chain
    public Request request() {
    }

    public StreamAllocation streamAllocation() {
    }

    @Override  // okhttp3.Interceptor$Chain
    public Chain withConnectTimeout(int v, TimeUnit timeUnit0) {
        int v1 = Util.checkDuration("timeout", ((long)v), timeUnit0);
        return new RealInterceptorChain(this.interceptors, this.streamAllocation, this.httpCodec, this.connection, this.index, this.request, this.call, this.eventListener, v1, this.readTimeout, this.writeTimeout);
    }

    @Override  // okhttp3.Interceptor$Chain
    public Chain withReadTimeout(int v, TimeUnit timeUnit0) {
        int v1 = Util.checkDuration("timeout", ((long)v), timeUnit0);
        return new RealInterceptorChain(this.interceptors, this.streamAllocation, this.httpCodec, this.connection, this.index, this.request, this.call, this.eventListener, this.connectTimeout, v1, this.writeTimeout);
    }

    @Override  // okhttp3.Interceptor$Chain
    public Chain withWriteTimeout(int v, TimeUnit timeUnit0) {
    }

    @Override  // okhttp3.Interceptor$Chain
    public int writeTimeoutMillis() {
    }
}

