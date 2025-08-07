package dji.thirdparty.okhttp3.internal.connection;

import dji.thirdparty.okhttp3.Address;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.CipherSuite;
import dji.thirdparty.okhttp3.Connection;
import dji.thirdparty.okhttp3.ConnectionPool;
import dji.thirdparty.okhttp3.EventListener;
import dji.thirdparty.okhttp3.Handshake;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Protocol;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Route;
import dji.thirdparty.okhttp3.internal.http.HttpCodec;
import dji.thirdparty.okhttp3.internal.http2.Http2Connection.Listener;
import dji.thirdparty.okhttp3.internal.http2.Http2Connection;
import dji.thirdparty.okhttp3.internal.http2.Http2Stream;
import dji.thirdparty.okhttp3.internal.platform.Platform;
import dji.thirdparty.okhttp3.internal.ws.RealWebSocket.Streams;
import java.io.IOException;
import java.net.ConnectException;
import java.net.Proxy.Type;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.util.List;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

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
        Proxy proxy0 = this.route.proxy();
        this.rawSocket = proxy0.type() == Proxy.Type.DIRECT || proxy0.type() == Proxy.Type.HTTP ? this.route.address().socketFactory().createSocket() : new Socket(proxy0);
        this.rawSocket.setSoTimeout(v1);
        try {
            Platform.get().connectSocket(this.rawSocket, this.route.socketAddress(), v);
        }
        catch(ConnectException connectException0) {
            ConnectException connectException1 = new ConnectException("Failed to connect to " + this.route.socketAddress());
            connectException1.initCause(connectException0);
            throw connectException1;
        }
        try {
            this.source = Okio.buffer(Okio.source(this.rawSocket));
            this.sink = Okio.buffer(Okio.sink(this.rawSocket));
            return;
        }
        catch(NullPointerException nullPointerException0) {
            if(!"throw with null exception".equals(nullPointerException0.getMessage())) {
                return;
            }
            throw new IOException(nullPointerException0);
        }
    }

    private void connectTls(ConnectionSpecSelector connectionSpecSelector0) throws IOException {
    }

    private void connectTunnel(int v, int v1, int v2, Call call0, EventListener eventListener0) throws IOException {
    }

    private Request createTunnel(int v, int v1, Request request0, HttpUrl httpUrl0) throws IOException {
    }

    private Request createTunnelRequest() {
    }

    private void establishProtocol(ConnectionSpecSelector connectionSpecSelector0, int v, Call call0, EventListener eventListener0) throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.Connection
    public Handshake handshake() {
    }

    public boolean isEligible(Address address0, Route route0) {
    }

    public boolean isHealthy(boolean z) {
    }

    public boolean isMultiplexed() {
        return this.http2Connection != null;
    }

    public HttpCodec newCodec(OkHttpClient okHttpClient0, Chain interceptor$Chain0, StreamAllocation streamAllocation0) throws SocketException {
    }

    public Streams newWebSocketStreams(StreamAllocation streamAllocation0) {
        return new Streams(true, this.source, this.sink, streamAllocation0) {
            final StreamAllocation val$streamAllocation;

            @Override
            public void close() throws IOException {
            }
        };
    }

    @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Connection$Listener
    public void onSettings(Http2Connection http2Connection0) {
        ConnectionPool connectionPool0 = this.connectionPool;
        synchronized(connectionPool0) {
            this.allocationLimit = http2Connection0.maxConcurrentStreams();
            return;
        }
    }

    @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Connection$Listener
    public void onStream(Http2Stream http2Stream0) throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.Connection
    public Protocol protocol() {
        return this.protocol;
    }

    @Override  // dji.thirdparty.okhttp3.Connection
    public Route route() {
        return this.route;
    }

    @Override  // dji.thirdparty.okhttp3.Connection
    public Socket socket() {
        return this.socket;
    }

    private void startHttp2(int v) throws IOException {
    }

    public boolean supportsUrl(HttpUrl httpUrl0) {
    }

    public static RealConnection testConnection(ConnectionPool connectionPool0, Route route0, Socket socket0, long v) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("Connection{");
        stringBuilder0.append(this.route.address().url().host());
        stringBuilder0.append(":");
        stringBuilder0.append(this.route.address().url().port());
        stringBuilder0.append(", proxy=");
        stringBuilder0.append(this.route.proxy());
        stringBuilder0.append(" hostAddress=");
        stringBuilder0.append(this.route.socketAddress());
        stringBuilder0.append(" cipherSuite=");
        Handshake handshake0 = this.handshake;
        CipherSuite cipherSuite0 = handshake0 == null ? "none" : handshake0.cipherSuite();
        stringBuilder0.append(cipherSuite0);
        stringBuilder0.append(" protocol=");
        stringBuilder0.append(this.protocol);
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }
}

