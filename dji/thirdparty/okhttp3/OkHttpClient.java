package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.Internal;
import dji.thirdparty.okhttp3.internal.cache.InternalCache;
import dji.thirdparty.okhttp3.internal.connection.RealConnection;
import dji.thirdparty.okhttp3.internal.connection.RouteDatabase;
import dji.thirdparty.okhttp3.internal.connection.StreamAllocation;
import dji.thirdparty.okhttp3.internal.platform.Platform;
import dji.thirdparty.okhttp3.internal.tls.CertificateChainCleaner;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class OkHttpClient implements Factory, dji.thirdparty.okhttp3.WebSocket.Factory, Cloneable {
    public static final class Builder {
        Authenticator authenticator;
        Cache cache;
        CertificateChainCleaner certificateChainCleaner;
        CertificatePinner certificatePinner;
        int connectTimeout;
        ConnectionPool connectionPool;
        List connectionSpecs;
        CookieJar cookieJar;
        Dispatcher dispatcher;
        Dns dns;
        dji.thirdparty.okhttp3.EventListener.Factory eventListenerFactory;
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

        public Builder certificatePinner(CertificatePinner certificatePinner0) {
            if(certificatePinner0 != null) {
                this.certificatePinner = certificatePinner0;
                return this;
            }
            throw new NullPointerException("certificatePinner == null");
        }

        public Builder connectTimeout(long v, TimeUnit timeUnit0) {
        }

        public Builder connectionPool(ConnectionPool connectionPool0) {
            if(connectionPool0 != null) {
                this.connectionPool = connectionPool0;
                return this;
            }
            throw new NullPointerException("connectionPool == null");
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

        public Builder eventListenerFactory(dji.thirdparty.okhttp3.EventListener.Factory eventListener$Factory0) {
        }

        public Builder followRedirects(boolean z) {
        }

        public Builder followSslRedirects(boolean z) {
        }

        public Builder hostnameVerifier(HostnameVerifier hostnameVerifier0) {
        }

        public List interceptors() {
        }

        public List networkInterceptors() {
        }

        public Builder pingInterval(long v, TimeUnit timeUnit0) {
        }

        public Builder protocols(List list0) {
        }

        public Builder proxy(Proxy proxy0) {
        }

        public Builder proxyAuthenticator(Authenticator authenticator0) {
        }

        public Builder proxySelector(ProxySelector proxySelector0) {
        }

        public Builder readTimeout(long v, TimeUnit timeUnit0) {
        }

        public Builder retryOnConnectionFailure(boolean z) {
            this.retryOnConnectionFailure = z;
            return this;
        }

        void setInternalCache(InternalCache internalCache0) {
        }

        public Builder socketFactory(SocketFactory socketFactory0) {
        }

        public Builder sslSocketFactory(SSLSocketFactory sSLSocketFactory0) {
            if(sSLSocketFactory0 != null) {
                this.sslSocketFactory = sSLSocketFactory0;
                this.certificateChainCleaner = Platform.get().buildCertificateChainCleaner(sSLSocketFactory0);
                return this;
            }
            throw new NullPointerException("sslSocketFactory == null");
        }

        public Builder sslSocketFactory(SSLSocketFactory sSLSocketFactory0, X509TrustManager x509TrustManager0) {
        }

        public Builder writeTimeout(long v, TimeUnit timeUnit0) {
        }
    }

    static final List DEFAULT_CONNECTION_SPECS;
    static final List DEFAULT_PROTOCOLS;
    final Authenticator authenticator;
    final Cache cache;
    final CertificateChainCleaner certificateChainCleaner;
    final CertificatePinner certificatePinner;
    final int connectTimeout;
    final ConnectionPool connectionPool;
    final List connectionSpecs;
    final CookieJar cookieJar;
    final Dispatcher dispatcher;
    final Dns dns;
    final dji.thirdparty.okhttp3.EventListener.Factory eventListenerFactory;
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
    }

    public OkHttpClient() {
        this(new Builder());
    }

    OkHttpClient(Builder okHttpClient$Builder0) {
    }

    public Authenticator authenticator() {
        return this.authenticator;
    }

    public Cache cache() {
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
    }

    public Dns dns() {
    }

    public dji.thirdparty.okhttp3.EventListener.Factory eventListenerFactory() {
    }

    public boolean followRedirects() {
    }

    public boolean followSslRedirects() {
    }

    public HostnameVerifier hostnameVerifier() {
    }

    public List interceptors() {
    }

    InternalCache internalCache() {
        return this.cache == null ? this.internalCache : this.cache.internalCache;
    }

    public List networkInterceptors() {
    }

    public Builder newBuilder() {
    }

    @Override  // dji.thirdparty.okhttp3.Call$Factory
    public Call newCall(Request request0) {
    }

    private static SSLSocketFactory newSslSocketFactory(X509TrustManager x509TrustManager0) {
    }

    @Override  // dji.thirdparty.okhttp3.WebSocket$Factory
    public WebSocket newWebSocket(Request request0, WebSocketListener webSocketListener0) {
    }

    public int pingIntervalMillis() {
    }

    public List protocols() {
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
        return this.sslSocketFactory;
    }

    public int writeTimeoutMillis() {
    }

    class dji.thirdparty.okhttp3.OkHttpClient.1 extends Internal {
        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public void addLenient(dji.thirdparty.okhttp3.Headers.Builder headers$Builder0, String s) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public void addLenient(dji.thirdparty.okhttp3.Headers.Builder headers$Builder0, String s, String s1) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public void apply(ConnectionSpec connectionSpec0, SSLSocket sSLSocket0, boolean z) {
            connectionSpec0.apply(sSLSocket0, z);
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public int code(dji.thirdparty.okhttp3.Response.Builder response$Builder0) {
            return response$Builder0.code;
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public boolean connectionBecameIdle(ConnectionPool connectionPool0, RealConnection realConnection0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public Socket deduplicate(ConnectionPool connectionPool0, Address address0, StreamAllocation streamAllocation0) {
            return connectionPool0.deduplicate(address0, streamAllocation0);
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public boolean equalsNonHost(Address address0, Address address1) {
            return address0.equalsNonHost(address1);
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public RealConnection get(ConnectionPool connectionPool0, Address address0, StreamAllocation streamAllocation0, Route route0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public boolean isInvalidHttpUrlHost(IllegalArgumentException illegalArgumentException0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public Call newWebSocketCall(OkHttpClient okHttpClient0, Request request0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public void put(ConnectionPool connectionPool0, RealConnection realConnection0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public RouteDatabase routeDatabase(ConnectionPool connectionPool0) {
            return connectionPool0.routeDatabase;
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public void setCache(Builder okHttpClient$Builder0, InternalCache internalCache0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.Internal
        public StreamAllocation streamAllocation(Call call0) {
        }
    }

}

