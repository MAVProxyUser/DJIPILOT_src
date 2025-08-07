package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.connection.RealConnection;
import dji.thirdparty.okhttp3.internal.connection.RouteDatabase;
import dji.thirdparty.okhttp3.internal.connection.StreamAllocation.StreamAllocationReference;
import dji.thirdparty.okhttp3.internal.connection.StreamAllocation;
import dji.thirdparty.okhttp3.internal.platform.Platform;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

public final class ConnectionPool {
    static final boolean $assertionsDisabled;
    private final Runnable cleanupRunnable;
    boolean cleanupRunning;
    private final Deque connections;
    private static final Executor executor;
    private final long keepAliveDurationNs;
    private final int maxIdleConnections;
    final RouteDatabase routeDatabase;

    static {
    }

    public ConnectionPool() {
    }

    public ConnectionPool(int v, long v1, TimeUnit timeUnit0) {
        this.cleanupRunnable = new Runnable() {
            @Override
            public void run() {
                while(true) {
                label_0:
                    long v = ConnectionPool.this.cleanup(System.nanoTime());
                    if(v == -1L) {
                        return;
                    }
                    if(v <= 0L) {
                        goto label_0;
                    }
                    ConnectionPool connectionPool0 = ConnectionPool.this;
                    __monitor_enter(connectionPool0);
                    try {
                        ConnectionPool.this.wait(v / 1000000L, ((int)(v - 1000000L * (v / 1000000L))));
                        goto label_8;
                    }
                    catch(InterruptedException unused_ex) {
                        try {
                        label_8:
                            __monitor_exit(connectionPool0);
                            goto label_0;
                        label_12:
                            __monitor_exit(connectionPool0);
                            throw throwable0;
                        }
                        catch(Throwable throwable0) {
                            goto label_12;
                        }
                    }
                    catch(Throwable throwable0) {
                        goto label_12;
                    }
                }
            }
        };
        this.connections = new ArrayDeque();
        this.routeDatabase = new RouteDatabase();
        this.maxIdleConnections = v;
        this.keepAliveDurationNs = timeUnit0.toNanos(v1);
        if(v1 > 0L) {
            return;
        }
        throw new IllegalArgumentException("keepAliveDuration <= 0: " + v1);
    }

    long cleanup(long v) {
    }

    boolean connectionBecameIdle(RealConnection realConnection0) {
        if(!realConnection0.noNewStreams && this.maxIdleConnections != 0) {
            this.notifyAll();
            return false;
        }
        this.connections.remove(realConnection0);
        return true;
    }

    public int connectionCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.connections.size();
    }

    Socket deduplicate(Address address0, StreamAllocation streamAllocation0) {
    }

    public void evictAll() {
    }

    @Nullable
    RealConnection get(Address address0, StreamAllocation streamAllocation0, Route route0) {
        for(Object object0: this.connections) {
            RealConnection realConnection0 = (RealConnection)object0;
            if(!realConnection0.isEligible(address0, route0)) {
                continue;
            }
            streamAllocation0.acquire(realConnection0, true);
            return realConnection0;
        }
        return null;
    }

    public int idleConnectionCount() {
    }

    private int pruneAndGetAllocationCount(RealConnection realConnection0, long v) {
        List list0 = realConnection0.allocations;
        int v1 = 0;
        while(v1 < list0.size()) {
            Reference reference0 = (Reference)list0.get(v1);
            if(reference0.get() != null) {
                ++v1;
                continue;
            }
            Platform.get().logCloseableLeak("A connection to " + realConnection0.route().address().url() + " was leaked. Did you forget to close a response body?", ((StreamAllocationReference)reference0).callStackTrace);
            list0.remove(v1);
            realConnection0.noNewStreams = true;
            if(!list0.isEmpty()) {
                continue;
            }
            realConnection0.idleAtNanos = v - this.keepAliveDurationNs;
            return 0;
        }
        return list0.size();
    }

    void put(RealConnection realConnection0) {
    }
}

