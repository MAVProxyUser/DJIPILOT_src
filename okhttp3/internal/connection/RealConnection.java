package okhttp3.internal.connection;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.ConnectionPool;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Interceptor.Chain;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Route;
import okhttp3.internal.http.HttpCodec;
import okhttp3.internal.http2.Http2Connection.Listener;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.ws.RealWebSocket.Streams;
import okio.BufferedSink;
import okio.BufferedSource;

public final class RealConnection extends Listener implements Connection {
    private static final int MAX_TUNNEL_ATTEMPTS;
    private static final String NPE_THROW_WITH_NULL;
    public int allocationLimit;
    public final List allocations;
    private final ConnectionPool connectionPool;
    private Handshake handshake;
    private Http2Connection http2Connection;
    public long idleAtNanos;
    public boolean noNewStreams;
    private Protocol protocol;
    private Socket rawSocket;
    private final Route route;
    private BufferedSink sink;
    private Socket socket;
    private BufferedSource source;
    public int successCount;

    public RealConnection(ConnectionPool connectionPool0, Route route0) {
    }

    public void cancel() {
    }

    public void connect(int v, int v1, int v2, int v3, boolean z, Call call0, EventListener eventListener0) {
    }

    private void connectSocket(int v, int v1, Call call0, EventListener eventListener0) throws IOException {
    }

    private void connectTls(ConnectionSpecSelector connectionSpecSelector0) throws IOException {
    }

    private void connectTunnel(int v, int v1, int v2, Call call0, EventListener eventListener0) throws IOException {
    }

    private Request createTunnel(int v, int v1, Request request0, HttpUrl httpUrl0) throws IOException {
    }

    private Request createTunnelRequest() throws IOException {
    }

    private void establishProtocol(ConnectionSpecSelector connectionSpecSelector0, int v, Call call0, EventListener eventListener0) throws IOException {
    }

    @Override  // okhttp3.Connection
    public Handshake handshake() {
    }

    public boolean isEligible(Address address0, Route route0) {
    }

    public boolean isHealthy(boolean z) {
        int v;
        if(!this.socket.isClosed() && !this.socket.isInputShutdown() && !this.socket.isOutputShutdown()) {
            Http2Connection http2Connection0 = this.http2Connection;
            if(http2Connection0 != null) {
                return http2Connection0.isShutdown() ^ 1;
            }
            if(z) {
                try {
                    v = this.socket.getSoTimeout();
                }
                catch(SocketTimeoutException unused_ex) {
                    return true;
                }
                catch(IOException unused_ex) {
                    return false;
                }
                try {
                    this.socket.setSoTimeout(1);
                    boolean z1 = this.source.exhausted();
                    goto label_12;
                }
                catch(Throwable throwable0) {
                }
                try {
                    this.socket.setSoTimeout(v);
                    throw throwable0;
                label_12:
                    if(z1) {
                        this.socket.setSoTimeout(v);
                        return false;
                    }
                    this.socket.setSoTimeout(v);
                    return true;
                }
                catch(SocketTimeoutException unused_ex) {
                    return true;
                }
                catch(IOException unused_ex) {
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean isMultiplexed() {
    }

    public HttpCodec newCodec(OkHttpClient okHttpClient0, Chain interceptor$Chain0, StreamAllocation streamAllocation0) throws SocketException {
    }

    public Streams newWebSocketStreams(StreamAllocation streamAllocation0) {

        class okhttp3.internal.connection.RealConnection.1 extends Streams {
            final StreamAllocation val$streamAllocation;

            okhttp3.internal.connection.RealConnection.1(RealConnection realConnection0, boolean z, BufferedSource bufferedSource0, BufferedSink bufferedSink0, StreamAllocation streamAllocation0) {
            }

            @Override
            public void close() throws IOException {
            }
        }

    }

    @Override  // okhttp3.internal.http2.Http2Connection$Listener
    public void onSettings(Http2Connection http2Connection0) {
        ConnectionPool connectionPool0 = this.connectionPool;
        synchronized(connectionPool0) {
            this.allocationLimit = http2Connection0.maxConcurrentStreams();
            return;
        }
    }

    @Override  // okhttp3.internal.http2.Http2Connection$Listener
    public void onStream(Http2Stream http2Stream0) throws IOException {
    }

    @Override  // okhttp3.Connection
    public Protocol protocol() {
    }

    @Override  // okhttp3.Connection
    public Route route() {
    }

    @Override  // okhttp3.Connection
    public Socket socket() {
    }

    private void startHttp2(int v) throws IOException {
    }

    public boolean supportsUrl(HttpUrl httpUrl0) {
    }

    public static RealConnection testConnection(ConnectionPool connectionPool0, Route route0, Socket socket0, long v) {
    }

    @Override
    public String toString() {
    }
}

