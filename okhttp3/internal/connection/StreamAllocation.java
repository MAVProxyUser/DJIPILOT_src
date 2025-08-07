package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.EventListener;
import okhttp3.Interceptor.Chain;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

public final class StreamAllocation {
    public static final class StreamAllocationReference extends WeakReference {
        public final Object callStackTrace;

        StreamAllocationReference(StreamAllocation streamAllocation0, Object object0) {
            super(streamAllocation0);
            this.callStackTrace = object0;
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
    }

    public void acquire(RealConnection realConnection0, boolean z) {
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
        return this.route != null || (this.routeSelection != null && (this.routeSelection.hasNext()) || (this.routeSelector.hasNext()));
    }

    public HttpCodec newStream(OkHttpClient okHttpClient0, Chain interceptor$Chain0, boolean z) {
    }

    public void noNewStreams() {
    }

    private void release(RealConnection realConnection0) {
    }

    public void release() {
    }

    public Socket releaseAndAcquire(RealConnection realConnection0) {
    }

    private Socket releaseIfNoNewStreams() {
    }

    public Route route() {
    }

    private RouteDatabase routeDatabase() {
    }

    public void streamFailed(IOException iOException0) {
        Socket socket0;
        boolean z;
        ConnectionPool connectionPool0 = this.connectionPool;
        synchronized(connectionPool0) {
            if((iOException0 instanceof StreamResetException)) {
                ErrorCode errorCode0 = ((StreamResetException)iOException0).errorCode;
                if(errorCode0 == ErrorCode.REFUSED_STREAM) {
                    ++this.refusedStreamCount;
                    if(this.refusedStreamCount <= 1) {
                        goto label_19;
                    }
                    this.route = null;
                    z = true;
                    goto label_20;
                }
                if(errorCode0 == ErrorCode.CANCEL) {
                    goto label_19;
                }
                this.route = null;
                z = true;
            }
            else {
                if(this.connection != null && (!this.connection.isMultiplexed() || ((iOException0 instanceof ConnectionShutdownException)))) {
                    if(this.connection.successCount == 0) {
                        if(this.route != null && iOException0 != null) {
                            this.routeSelector.connectFailed(this.route, iOException0);
                        }
                        this.route = null;
                    }
                    z = true;
                    goto label_20;
                }
            label_19:
                z = false;
            }
        label_20:
            socket0 = this.deallocate(z, false, true);
        }
        Util.closeQuietly(socket0);
    }

    public void streamFinished(boolean z, HttpCodec httpCodec0, long v, IOException iOException0) {
        Socket socket0;
        ConnectionPool connectionPool0 = this.connectionPool;
        __monitor_enter(connectionPool0);
        if(httpCodec0 != null) {
            try {
                if(httpCodec0 != this.codec) {
                    throw new IllegalStateException("expected " + this.codec + " but was " + httpCodec0);
                }
                if(!z) {
                    ++this.connection.successCount;
                }
                socket0 = this.deallocate(z, false, true);
                boolean z1 = this.released;
                __monitor_exit(connectionPool0);
            }
            catch(Throwable throwable0) {
                goto label_18;
            }
            Util.closeQuietly(socket0);
            if(iOException0 != null) {
                Internal.instance.timeoutExit(this.call, iOException0);
                return;
            }
            if(z1) {
                Internal.instance.timeoutExit(this.call, null);
            }
            return;
        }
        try {
            throw new IllegalStateException("expected " + this.codec + " but was " + httpCodec0);
        label_18:
            __monitor_exit(connectionPool0);
        }
        catch(Throwable throwable0) {
            goto label_18;
        }
        throw throwable0;
    }

    @Override
    public String toString() {
    }
}

