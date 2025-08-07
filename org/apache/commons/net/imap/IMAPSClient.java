package org.apache.commons.net.imap;

import java.io.IOException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.util.SSLContextUtils;

public class IMAPSClient extends IMAPClient {
    public static final int DEFAULT_IMAPS_PORT;
    public static final String DEFAULT_PROTOCOL;
    private SSLContext context;
    private HostnameVerifier hostnameVerifier;
    private final boolean isImplicit;
    private KeyManager keyManager;
    private final String protocol;
    private String[] protocols;
    private String[] suites;
    private boolean tlsEndpointChecking;
    private TrustManager trustManager;

    public IMAPSClient() {
    }

    public IMAPSClient(String s) {
    }

    public IMAPSClient(String s, boolean z) {
    }

    public IMAPSClient(String s, boolean z, SSLContext sSLContext0) {
    }

    public IMAPSClient(SSLContext sSLContext0) {
    }

    public IMAPSClient(boolean z) {
    }

    public IMAPSClient(boolean z, SSLContext sSLContext0) {
    }

    @Override  // org.apache.commons.net.imap.IMAP
    public void _connectAction_() throws IOException {
        if(this.isImplicit) {
            this.performSSLNegotiation();
        }
        super._connectAction_();
    }

    public boolean execTLS() throws SSLException, IOException {
        if(this.sendCommand("STARTTLS") != 0) {
            return false;
        }
        this.performSSLNegotiation();
        return true;
    }

    public String[] getEnabledCipherSuites() {
    }

    public String[] getEnabledProtocols() {
    }

    public HostnameVerifier getHostnameVerifier() {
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
        return this.tlsEndpointChecking;
    }

    private void performSSLNegotiation() throws IOException {
    }

    public void setEnabledCipherSuites(String[] arr_s) {
    }

    public void setEnabledProtocols(String[] arr_s) {
    }

    public void setEndpointCheckingEnabled(boolean z) {
    }

    public void setHostnameVerifier(HostnameVerifier hostnameVerifier0) {
    }

    public void setKeyManager(KeyManager keyManager0) {
    }

    public void setTrustManager(TrustManager trustManager0) {
    }
}

