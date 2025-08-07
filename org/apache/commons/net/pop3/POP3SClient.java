package org.apache.commons.net.pop3;

import java.io.IOException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.util.SSLContextUtils;

public class POP3SClient extends POP3Client {
    private static final int DEFAULT_POP3S_PORT;
    private static final String DEFAULT_PROTOCOL;
    private SSLContext context;
    private HostnameVerifier hostnameVerifier;
    private final boolean isImplicit;
    private KeyManager keyManager;
    private final String protocol;
    private String[] protocols;
    private String[] suites;
    private boolean tlsEndpointChecking;
    private TrustManager trustManager;

    public POP3SClient() {
    }

    public POP3SClient(String s) {
    }

    public POP3SClient(String s, boolean z) {
    }

    public POP3SClient(String s, boolean z, SSLContext sSLContext0) {
    }

    public POP3SClient(SSLContext sSLContext0) {
    }

    public POP3SClient(boolean z) {
    }

    public POP3SClient(boolean z, SSLContext sSLContext0) {
    }

    @Override  // org.apache.commons.net.pop3.POP3
    public void _connectAction_() throws IOException {
    }

    public boolean execTLS() throws SSLException, IOException {
    }

    public String[] getEnabledCipherSuites() {
        return (this._socket_ instanceof SSLSocket) ? ((SSLSocket)this._socket_).getEnabledCipherSuites() : null;
    }

    public String[] getEnabledProtocols() {
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    private KeyManager getKeyManager() {
    }

    public TrustManager getTrustManager() {
        return this.trustManager;
    }

    private void initSSLContext() throws IOException {
        if(this.context == null) {
            KeyManager keyManager0 = this.getKeyManager();
            TrustManager trustManager0 = this.getTrustManager();
            this.context = SSLContextUtils.createSSLContext(this.protocol, keyManager0, trustManager0);
        }
    }

    public boolean isEndpointCheckingEnabled() {
    }

    private void performSSLNegotiation() throws IOException {
    }

    public void setEnabledCipherSuites(String[] arr_s) {
    }

    public void setEnabledProtocols(String[] arr_s) {
    }

    public void setEndpointCheckingEnabled(boolean z) {
        this.tlsEndpointChecking = z;
    }

    public void setHostnameVerifier(HostnameVerifier hostnameVerifier0) {
    }

    public void setKeyManager(KeyManager keyManager0) {
    }

    public void setTrustManager(TrustManager trustManager0) {
    }
}

