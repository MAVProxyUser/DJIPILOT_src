package okhttp3;

import java.net.Socket;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.connection.StreamAllocation;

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
    }

    long cleanup(long v) {
    }

    boolean connectionBecameIdle(RealConnection realConnection0) {
    }

    public int connectionCount() {
    }

    Socket deduplicate(Address address0, StreamAllocation streamAllocation0) {
    }

    public void evictAll() {
    }

    RealConnection get(Address address0, StreamAllocation streamAllocation0, Route route0) {
    }

    public int idleConnectionCount() {
    }

    private int pruneAndGetAllocationCount(RealConnection realConnection0, long v) {
    }

    void put(RealConnection realConnection0) {
    }

    class okhttp3.ConnectionPool.1 implements Runnable {
        okhttp3.ConnectionPool.1(ConnectionPool connectionPool0) {
        }

        @Override
        public void run() {
        }
    }

}

