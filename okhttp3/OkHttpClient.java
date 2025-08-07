package okhttp3;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.cache.InternalCache;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.ws.RealWebSocket;

public class OkHttpClient implements Cloneable, Factory, okhttp3.WebSocket.Factory {
    public static final class Builder {
        Authenticator authenticator;
        Cache cache;
        int callTimeout;
        CertificateChainCleaner certificateChainCleaner;
        CertificatePinner certificatePinner;
        int connectTimeout;
        ConnectionPool connectionPool;
        List connectionSpecs;
        CookieJar cookieJar;
        Dispatcher dispatcher;
        Dns dns;
        okhttp3.EventListener.Factory eventListenerFactory;
        boolean followRedirects;
        boolean followSslRedirects;
        HostnameVerifier hostnameVerifier;
        final List interceptors;
        InternalCache internalCache;
        final List networkInterceptors;
        int pingInterval;
        List protocols;
        Proxy proxy;
        Authenticator proxyAuthenticator;
        ProxySelector proxySelector;
        int readTimeout;
        boolean retryOnConnectionFailure;
        SocketFactory socketFactory;
        SSLSocketFactory sslSocketFactory;
        int writeTimeout;

        public Builder() {
        }

        Builder(OkHttpClient okHttpClient0) {
        }

        public Builder addInterceptor(Interceptor interceptor0) {
        }

        public Builder addNetworkInterceptor(Interceptor interceptor0) {
            if(interceptor0 != null) {
                this.networkInterceptors.add(interceptor0);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        public Builder authenticator(Authenticator authenticator0) {
        }

        public OkHttpClient build() {
        }

        public Builder cache(Cache cache0) {
        }

        public Builder callTimeout(long v, TimeUnit timeUnit0) {
        }

        public Builder callTimeout(Duration duration0) {
        }

        public Builder certificatePinner(CertificatePinner certificatePinner0) {
            if(certificatePinner0 != null) {
                this.certificatePinner = certificatePinner0;
                return this;
            }
            throw new NullPointerException("certificatePinner == null");
        }

        public Builder connectTimeout(long v, TimeUnit timeUnit0) {
        }

        public Builder connectTimeout(Duration duration0) {
            this.connectTimeout = Util.checkDuration("timeout", duration0.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public Builder connectionPool(ConnectionPool connectionPool0) {
        }

        public Builder connectionSpecs(List list0) {
        }

        public Builder cookieJar(CookieJar cookieJar0) {
        }

        public Builder dispatcher(Dispatcher dispatcher0) {
        }

        public Builder dns(Dns dns0) {
        }

        public Builder eventListener(EventListener eventListener0) {
        }

        public Builder eventListenerFactory(okhttp3.EventListener.Factory eventListener$Factory0) {
        }

        public Builder followRedirects(boolean z) {
        }

        public Builder followSslRedirects(boolean z) {
        }

        public Builder hostnameVerifier(HostnameVerifier hostnameVerifier0) {
        }

        public List interceptors() {
            return this.interceptors;
        }

        public List networkInterceptors() {
            return this.networkInterceptors;
        }

        public Builder pingInterval(long v, TimeUnit timeUnit0) {
        }

        public Builder pingInterval(Duration duration0) {
        }

        public Builder protocols(List list0) {
        }

        public Builder proxy(Proxy proxy0) {
        }

        public Builder proxyAuthenticator(Authenticator authenticator0) {
        }

        public Builder proxySelector(ProxySelector proxySelector0) {
            if(proxySelector0 != null) {
                this.proxySelector = proxySelector0;
                return this;
            }
            throw new NullPointerException("proxySelector == null");
        }

        public Builder readTimeout(long v, TimeUnit timeUnit0) {
        }

        public Builder readTimeout(Duration duration0) {
        }

        public Builder retryOnConnectionFailure(boolean z) {
        }

        void setInternalCache(InternalCache internalCache0) {
        }

        public Builder socketFactory(SocketFactory socketFactory0) {
            if(socketFactory0 != null) {
                this.socketFactory = socketFactory0;
                return this;
            }
            throw new NullPointerException("socketFactory == null");
        }

        public Builder sslSocketFactory(SSLSocketFactory sSLSocketFactory0) {
        }

        public Builder sslSocketFactory(SSLSocketFactory sSLSocketFactory0, X509TrustManager x509TrustManager0) {
        }

        public Builder writeTimeout(long v, TimeUnit timeUnit0) {
        }

        public Builder writeTimeout(Duration duration0) {
        }
    }

    static final List DEFAULT_CONNECTION_SPECS;
    static final List DEFAULT_PROTOCOLS;
    final Authenticator authenticator;
    final Cache cache;
    final int callTimeout;
    final CertificateChainCleaner certificateChainCleaner;
    final CertificatePinner certificatePinner;
    final int connectTimeout;
    final ConnectionPool connectionPool;
    final List connectionSpecs;
    final CookieJar cookieJar;
    final Dispatcher dispatcher;
    final Dns dns;
    final okhttp3.EventListener.Factory eventListenerFactory;
    final boolean followRedirects;
    final boolean followSslRedirects;
    final HostnameVerifier hostnameVerifier;
    final List interceptors;
    final InternalCache internalCache;
    final List networkInterceptors;
    final int pingInterval;
    final List protocols;
    final Proxy proxy;
    final Authenticator proxyAuthenticator;
    final ProxySelector proxySelector;
    final int readTimeout;
    final boolean retryOnConnectionFailure;
    final SocketFactory socketFactory;
    final SSLSocketFactory sslSocketFactory;
    final int writeTimeout;

    static {
        OkHttpClient.DEFAULT_PROTOCOLS = Util.immutableList(new Protocol[]{Protocol.HTTP_2, Protocol.HTTP_1_1});
        OkHttpClient.DEFAULT_CONNECTION_SPECS = Util.immutableList(new ConnectionSpec[]{ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT});
        Internal.instance = new Internal() {
            @Override  // okhttp3.internal.Internal
            public void addLenient(okhttp3.Headers.Builder headers$Builder0, String s) {
                headers$Builder0.addLenient(s);
            }

            @Override  // okhttp3.internal.Internal
            public void addLenient(okhttp3.Headers.Builder headers$Builder0, String s, String s1) {
            }

            @Override  // okhttp3.internal.Internal
            public void apply(ConnectionSpec connectionSpec0, SSLSocket sSLSocket0, boolean z) {
            }

            @Override  // okhttp3.internal.Internal
            public int code(okhttp3.Response.Builder response$Builder0) {
            }

            @Override  // okhttp3.internal.Internal
            public boolean connectionBecameIdle(ConnectionPool connectionPool0, RealConnection realConnection0) {
            }

            @Override  // okhttp3.internal.Internal
            public Socket deduplicate(ConnectionPool connectionPool0, Address address0, StreamAllocation streamAllocation0) {
            }

            @Override  // okhttp3.internal.Internal
            public boolean equalsNonHost(Address address0, Address address1) {
            }

            @Override  // okhttp3.internal.Internal
            public RealConnection get(ConnectionPool connectionPool0, Address address0, StreamAllocation streamAllocation0, Route route0) {
                return connectionPool0.get(address0, streamAllocation0, route0);
            }

            @Override  // okhttp3.internal.Internal
            public boolean isInvalidHttpUrlHost(IllegalArgumentException illegalArgumentException0) {
            }

            @Override  // okhttp3.internal.Internal
            public Call newWebSocketCall(OkHttpClient okHttpClient0, Request request0) {
            }

            @Override  // okhttp3.internal.Internal
            public void put(ConnectionPool connectionPool0, RealConnection realConnection0) {
            }

            @Override  // okhttp3.internal.Internal
            public RouteDatabase routeDatabase(ConnectionPool connectionPool0) {
            }

            @Override  // okhttp3.internal.Internal
            public void setCache(Builder okHttpClient$Builder0, InternalCache internalCache0) {
            }

            @Override  // okhttp3.internal.Internal
            public StreamAllocation streamAllocation(Call call0) {
            }

            @Override  // okhttp3.internal.Internal
            public IOException timeoutExit(Call call0, IOException iOException0) {
            }
        };
    }

    public OkHttpClient() {
    }

    OkHttpClient(Builder okHttpClient$Builder0) {
    }

    public Authenticator authenticator() {
    }

    public Cache cache() {
    }

    public int callTimeoutMillis() {
    }

    public CertificatePinner certificatePinner() {
    }

    public int connectTimeoutMillis() {
    }

    public ConnectionPool connectionPool() {
    }

    public List connectionSpecs() {
    }

    public CookieJar cookieJar() {
    }

    public Dispatcher dispatcher() {
        return this.dispatcher;
    }

    public Dns dns() {
    }

    public okhttp3.EventListener.Factory eventListenerFactory() {
    }

    public boolean followRedirects() {
    }

    public boolean followSslRedirects() {
    }

    public HostnameVerifier hostnameVerifier() {
    }

    public List interceptors() {
        return this.interceptors;
    }

    InternalCache internalCache() {
    }

    public List networkInterceptors() {
    }

    public Builder newBuilder() {
    }

    @Override  // okhttp3.Call$Factory
    public Call newCall(Request request0) {
    }

    private static SSLSocketFactory newSslSocketFactory(X509TrustManager x509TrustManager0) {
    }

    @Override  // okhttp3.WebSocket$Factory
    public WebSocket newWebSocket(Request request0, WebSocketListener webSocketListener0) {
        WebSocket webSocket0 = new RealWebSocket(request0, webSocketListener0, new Random(), ((long)this.pingInterval));
        ((RealWebSocket)webSocket0).connect(this);
        return webSocket0;
    }

    public int pingIntervalMillis() {
    }

    public List protocols() {
        return this.protocols;
    }

    public Proxy proxy() {
    }

    public Authenticator proxyAuthenticator() {
    }

    public ProxySelector proxySelector() {
    }

    public int readTimeoutMillis() {
    }

    public boolean retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    public SocketFactory socketFactory() {
    }

    public SSLSocketFactory sslSocketFactory() {
    }

    public int writeTimeoutMillis() {
    }
}

