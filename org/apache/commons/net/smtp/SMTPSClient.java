package org.apache.commons.net.smtp;

import java.io.IOException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.util.SSLContextUtils;

public class SMTPSClient extends SMTPClient {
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

    public SMTPSClient() {
    }

    public SMTPSClient(String s) {
    }

    public SMTPSClient(String s, boolean z) {
    }

    public SMTPSClient(String s, boolean z, String s1) {
    }

    public SMTPSClient(SSLContext sSLContext0) {
    }

    public SMTPSClient(boolean z) {
    }

    public SMTPSClient(boolean z, SSLContext sSLContext0) {
        this.context = null;
        this.suites = null;
        this.protocols = null;
        this.trustManager = null;
        this.keyManager = null;
        this.hostnameVerifier = null;
        this.isImplicit = z;
        this.context = sSLContext0;
        this.protocol = "TLS";
    }

    @Override  // org.apache.commons.net.smtp.SMTP
    public void _connectAction_() throws IOException {
    }

    public boolean execTLS() throws IOException {
    }

    public String[] getEnabledCipherSuites() {
    }

    public String[] getEnabledProtocols() {
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    public KeyManager getKeyManager() {
    }

    public TrustManager getTrustManager() {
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
        this.suites = new String[arr_s.length];
        System.arraycopy(arr_s, 0, this.suites, 0, arr_s.length);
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

