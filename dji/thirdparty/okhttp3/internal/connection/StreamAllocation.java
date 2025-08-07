package dji.thirdparty.okhttp3.internal.connection;

import dji.thirdparty.okhttp3.Address;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.ConnectionPool;
import dji.thirdparty.okhttp3.EventListener;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Route;
import dji.thirdparty.okhttp3.internal.Util;
import dji.thirdparty.okhttp3.internal.http.HttpCodec;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;

public final class StreamAllocation {
    public static final class StreamAllocationReference extends WeakReference {
        public final Object callStackTrace;

        StreamAllocationReference(StreamAllocation streamAllocation0, Object object0) {
        }
    }

    static final boolean $assertionsDisabled;
    public final Address address;
    public final Call call;
    private final Object callStackTrace;
    private boolean canceled;
    private HttpCodec codec;
    private RealConnection connection;
    private final ConnectionPool connectionPool;
    public final EventListener eventListener;
    private int refusedStreamCount;
    private boolean released;
    private boolean reportedAcquired;
    private Route route;
    private Selection routeSelection;
    private final RouteSelector routeSelector;

    static {
    }

    public StreamAllocation(ConnectionPool connectionPool0, Address address0, Call call0, EventListener eventListener0, Object object0) {
        this.connectionPool = connectionPool0;
        this.address = address0;
        this.call = call0;
        this.eventListener = eventListener0;
        this.routeSelector = new RouteSelector(address0, this.routeDatabase(), call0, eventListener0);
        this.callStackTrace = object0;
    }

    public void acquire(RealConnection realConnection0, boolean z) {
        if(this.connection == null) {
            this.connection = realConnection0;
            this.reportedAcquired = z;
            StreamAllocationReference streamAllocation$StreamAllocationReference0 = new StreamAllocationReference(this, this.callStackTrace);
            realConnection0.allocations.add(streamAllocation$StreamAllocationReference0);
            return;
        }
        throw new IllegalStateException();
    }

    public void cancel() {
    }

    public HttpCodec codec() {
    }

    public RealConnection connection() {
    }

    private Socket deallocate(boolean z, boolean z1, boolean z2) {
    }

    private RealConnection findConnection(int v, int v1, int v2, int v3, boolean z) throws IOException {
    }

    private RealConnection findHealthyConnection(int v, int v1, int v2, int v3, boolean z, boolean z1) throws IOException {
    }

    public boolean hasMoreRoutes() {
    }

    public HttpCodec newStream(OkHttpClient okHttpClient0, Chain interceptor$Chain0, boolean z) {
        ConnectionPool connectionPool0;
        HttpCodec httpCodec0;
        int v = interceptor$Chain0.connectTimeoutMillis();
        int v1 = interceptor$Chain0.readTimeoutMillis();
        int v2 = interceptor$Chain0.writeTimeoutMillis();
        try {
            httpCodec0 = this.findHealthyConnection(v, v1, v2, okHttpClient0.pingIntervalMillis(), okHttpClient0.retryOnConnectionFailure(), z).newCodec(okHttpClient0, interceptor$Chain0, this);
            connectionPool0 = this.connectionPool;
            __monitor_enter(connectionPool0);
        }
        catch(IOException iOException0) {
            throw new RouteException(iOException0);
        }
        try {
            this.codec = httpCodec0;
            __monitor_exit(connectionPool0);
            return httpCodec0;
        label_10:
            __monitor_exit(connectionPool0);
        }
        catch(Throwable throwable0) {
            goto label_10;
        }
        try {
            throw throwable0;
        }
        catch(IOException iOException0) {
        }
        throw new RouteException(iOException0);
    }

    public void noNewStreams() {
    }

    private void release(RealConnection realConnection0) {
    }

    public void release() {
        Socket socket0;
        ConnectionPool connectionPool0 = this.connectionPool;
        synchronized(connectionPool0) {
            socket0 = this.deallocate(false, true, false);
        }
        Util.closeQuietly(socket0);
    }

    public Socket releaseAndAcquire(RealConnection realConnection0) {
    }

    private Socket releaseIfNoNewStreams() {
        return this.connection == null || !this.connection.noNewStreams ? null : this.deallocate(false, false, true);
    }

    public Route route() {
    }

    private RouteDatabase routeDatabase() {
    }

    public void streamFailed(IOException iOException0) {
    }

    public void streamFinished(boolean z, HttpCodec httpCodec0, long v, IOException iOException0) {
    }

    @Override
    public String toString() {
    }
}

