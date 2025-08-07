package com.amazonaws;

import com.amazonaws.retry.RetryPolicy;
import java.net.InetAddress;
import javax.net.ssl.TrustManager;

public class ClientConfiguration {
    public static final int DEFAULT_CONNECTION_TIMEOUT;
    public static final int DEFAULT_MAX_CONNECTIONS;
    public static final RetryPolicy DEFAULT_RETRY_POLICY;
    public static final int DEFAULT_SOCKET_TIMEOUT;
    public static final String DEFAULT_USER_AGENT;
    public static final boolean DEFAULT_USE_REAPER;
    private int connectionTimeout;
    private boolean curlLogging;
    private boolean enableGzip;
    private InetAddress localAddress;
    private int maxConnections;
    private int maxErrorRetry;
    private boolean preemptiveBasicProxyAuth;
    private Protocol protocol;
    private String proxyDomain;
    private String proxyHost;
    private String proxyPassword;
    private int proxyPort;
    private String proxyUsername;
    private String proxyWorkstation;
    private RetryPolicy retryPolicy;
    private String signerOverride;
    private int socketReceiveBufferSizeHint;
    private int socketSendBufferSizeHint;
    private int socketTimeout;
    private TrustManager trustManager;
    private boolean useReaper;
    private String userAgent;

    static {
    }

    public ClientConfiguration() {
        this.userAgent = ClientConfiguration.DEFAULT_USER_AGENT;
        this.maxErrorRetry = -1;
        this.retryPolicy = ClientConfiguration.DEFAULT_RETRY_POLICY;
        this.protocol = Protocol.HTTPS;
        this.proxyHost = null;
        this.proxyPort = -1;
        this.proxyUsername = null;
        this.proxyPassword = null;
        this.proxyDomain = null;
        this.proxyWorkstation = null;
        this.maxConnections = 10;
        this.socketTimeout = 15000;
        this.connectionTimeout = 15000;
        this.socketSendBufferSizeHint = 0;
        this.socketReceiveBufferSizeHint = 0;
        this.useReaper = true;
        this.trustManager = null;
        this.curlLogging = false;
        this.enableGzip = false;
    }

    public ClientConfiguration(ClientConfiguration clientConfiguration0) {
    }

    public int getConnectionTimeout() {
    }

    public InetAddress getLocalAddress() {
    }

    public int getMaxConnections() {
        return this.maxConnections;
    }

    public int getMaxErrorRetry() {
        return this.maxErrorRetry;
    }

    public Protocol getProtocol() {
    }

    public String getProxyDomain() {
    }

    public String getProxyHost() {
    }

    public String getProxyPassword() {
    }

    public int getProxyPort() {
    }

    public String getProxyUsername() {
    }

    public String getProxyWorkstation() {
    }

    public RetryPolicy getRetryPolicy() {
        return this.retryPolicy;
    }

    public String getSignerOverride() {
    }

    public int[] getSocketBufferSizeHints() {
    }

    public int getSocketTimeout() {
        return this.socketTimeout;
    }

    public TrustManager getTrustManager() {
    }

    public String getUserAgent() {
    }

    public boolean isCurlLogging() {
        return this.curlLogging;
    }

    public boolean isEnableGzip() {
        return this.enableGzip;
    }

    public boolean isPreemptiveBasicProxyAuth() {
    }

    public void setConnectionTimeout(int v) {
        this.connectionTimeout = v;
    }

    public void setCurlLogging(boolean z) {
    }

    public void setEnableGzip(boolean z) {
        this.enableGzip = z;
    }

    public void setLocalAddress(InetAddress inetAddress0) {
    }

    public void setMaxConnections(int v) {
    }

    public void setMaxErrorRetry(int v) {
    }

    public void setPreemptiveBasicProxyAuth(Boolean boolean0) {
    }

    public void setProtocol(Protocol protocol0) {
        this.protocol = protocol0;
    }

    public void setProxyDomain(String s) {
    }

    public void setProxyHost(String s) {
    }

    public void setProxyPassword(String s) {
    }

    public void setProxyPort(int v) {
    }

    public void setProxyUsername(String s) {
    }

    @Deprecated
    public void setProxyWorkstation(String s) {
        this.proxyWorkstation = s;
    }

    public void setRetryPolicy(RetryPolicy retryPolicy0) {
    }

    public void setSignerOverride(String s) {
    }

    public void setSocketBufferSizeHints(int v, int v1) {
    }

    public void setSocketTimeout(int v) {
    }

    public void setTrustManager(TrustManager trustManager0) {
    }

    public void setUseReaper(boolean z) {
    }

    public void setUserAgent(String s) {
    }

    public boolean useReaper() {
    }

    public ClientConfiguration withConnectionTimeout(int v) {
    }

    public ClientConfiguration withCurlLogging(boolean z) {
    }

    public ClientConfiguration withEnableGzip(boolean z) {
    }

    public ClientConfiguration withLocalAddress(InetAddress inetAddress0) {
        this.setLocalAddress(inetAddress0);
        return this;
    }

    public ClientConfiguration withMaxConnections(int v) {
        this.setMaxConnections(v);
        return this;
    }

    public ClientConfiguration withMaxErrorRetry(int v) {
        this.setMaxErrorRetry(v);
        return this;
    }

    public ClientConfiguration withPreemptiveBasicProxyAuth(boolean z) {
        this.setPreemptiveBasicProxyAuth(Boolean.valueOf(z));
        return this;
    }

    public ClientConfiguration withProtocol(Protocol protocol0) {
    }

    public ClientConfiguration withProxyDomain(String s) {
    }

    public ClientConfiguration withProxyHost(String s) {
        this.setProxyHost(s);
        return this;
    }

    public ClientConfiguration withProxyPassword(String s) {
    }

    public ClientConfiguration withProxyPort(int v) {
    }

    public ClientConfiguration withProxyUsername(String s) {
    }

    public ClientConfiguration withProxyWorkstation(String s) {
    }

    public ClientConfiguration withReaper(boolean z) {
    }

    public ClientConfiguration withRetryPolicy(RetryPolicy retryPolicy0) {
    }

    public ClientConfiguration withSignerOverride(String s) {
    }

    public ClientConfiguration withSocketBufferSizeHints(int v, int v1) {
    }

    public ClientConfiguration withSocketTimeout(int v) {
    }

    public ClientConfiguration withTrustManager(TrustManager trustManager0) {
    }

    public ClientConfiguration withUserAgent(String s) {
    }
}

