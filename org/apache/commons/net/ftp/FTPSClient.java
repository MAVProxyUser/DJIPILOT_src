package org.apache.commons.net.ftp;

import java.io.IOException;
import java.net.Socket;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.util.Base64;
import org.apache.commons.net.util.SSLContextUtils;

public class FTPSClient extends FTPClient {
    private static final String CMD_ADAT;
    private static final String CMD_AUTH;
    private static final String CMD_CCC;
    private static final String CMD_CONF;
    private static final String CMD_ENC;
    private static final String CMD_MIC;
    private static final String CMD_PBSZ;
    private static final String CMD_PROT;
    public static final int DEFAULT_FTPS_DATA_PORT;
    public static final int DEFAULT_FTPS_PORT;
    private static final String DEFAULT_PROT;
    private static final String DEFAULT_PROTOCOL;
    public static String KEYSTORE_ALGORITHM;
    private static final String[] PROT_COMMAND_VALUE;
    public static String PROVIDER;
    public static String STORE_TYPE;
    public static String TRUSTSTORE_ALGORITHM;
    private String auth;
    private SSLContext context;
    private HostnameVerifier hostnameVerifier;
    private boolean isClientMode;
    private boolean isCreation;
    private final boolean isImplicit;
    private boolean isNeedClientAuth;
    private boolean isWantClientAuth;
    private KeyManager keyManager;
    private Socket plainSocket;
    private final String protocol;
    private String[] protocols;
    private String[] suites;
    private boolean tlsEndpointChecking;
    private TrustManager trustManager;

    static {
        FTPSClient.PROT_COMMAND_VALUE = new String[]{"C", "E", "S", "P"};
    }

    public FTPSClient() {
    }

    public FTPSClient(String s) {
    }

    public FTPSClient(String s, boolean z) {
    }

    public FTPSClient(SSLContext sSLContext0) {
        this(false, sSLContext0);
    }

    public FTPSClient(boolean z) {
    }

    public FTPSClient(boolean z, SSLContext sSLContext0) {
        this("TLS", z);
        this.context = sSLContext0;
    }

    @Override  // org.apache.commons.net.ftp.FTPClient
    public void _connectAction_() throws IOException {
    }

    @Override  // org.apache.commons.net.ftp.FTPClient
    protected Socket _openDataConnection_(int v, String s) throws IOException {
    }

    @Override  // org.apache.commons.net.ftp.FTPClient
    protected Socket _openDataConnection_(String s, String s1) throws IOException {
        Socket socket0 = super._openDataConnection_(s, s1);
        if((socket0 instanceof SSLSocket)) {
            ((SSLSocket)socket0).setUseClientMode(this.isClientMode);
            ((SSLSocket)socket0).setEnableSessionCreation(this.isCreation);
            if(!this.isClientMode) {
                ((SSLSocket)socket0).setNeedClientAuth(this.isNeedClientAuth);
                ((SSLSocket)socket0).setWantClientAuth(this.isWantClientAuth);
            }
            String[] arr_s = this.suites;
            if(arr_s != null) {
                ((SSLSocket)socket0).setEnabledCipherSuites(arr_s);
            }
            String[] arr_s1 = this.protocols;
            if(arr_s1 != null) {
                ((SSLSocket)socket0).setEnabledProtocols(arr_s1);
            }
            ((SSLSocket)socket0).startHandshake();
        }
        return socket0;
    }

    protected void _prepareDataSocket_(Socket socket0) throws IOException {
    }

    private boolean checkPROTValue(String s) {
    }

    @Override  // org.apache.commons.net.ftp.FTPClient
    public void disconnect() throws IOException {
        super.disconnect();
        Socket socket0 = this.plainSocket;
        if(socket0 != null) {
            socket0.close();
        }
        this.setSocketFactory(null);
        this.setServerSocketFactory(null);
    }

    public int execADAT(byte[] arr_b) throws IOException {
    }

    public int execAUTH(String s) throws IOException {
    }

    protected void execAUTH() throws SSLException, IOException {
    }

    public int execCCC() throws IOException {
    }

    public int execCONF(byte[] arr_b) throws IOException {
    }

    public int execENC(byte[] arr_b) throws IOException {
    }

    public int execMIC(byte[] arr_b) throws IOException {
    }

    public void execPBSZ(long v) throws SSLException, IOException {
        if(v >= 0L && 0xFFFFFFFFL >= v) {
            if(200 == this.sendCommand("PBSZ", String.valueOf(v))) {
                return;
            }
            throw new SSLException(this.getReplyString());
        }
        throw new IllegalArgumentException();
    }

    public void execPROT(String s) throws SSLException, IOException {
    }

    private String extractPrefixedData(String s, String s1) {
        int v = s1.indexOf(s);
        return v == -1 ? null : s1.substring(v + s.length()).trim();
    }

    public String getAuthValue() {
    }

    public boolean getEnableSessionCreation() {
    }

    public String[] getEnabledCipherSuites() {
    }

    public String[] getEnabledProtocols() {
        return (this._socket_ instanceof SSLSocket) ? ((SSLSocket)this._socket_).getEnabledProtocols() : null;
    }

    public HostnameVerifier getHostnameVerifier() {
    }

    private KeyManager getKeyManager() {
        return this.keyManager;
    }

    public boolean getNeedClientAuth() {
        return (this._socket_ instanceof SSLSocket) ? ((SSLSocket)this._socket_).getNeedClientAuth() : false;
    }

    public TrustManager getTrustManager() {
        return this.trustManager;
    }

    public boolean getUseClientMode() {
        return (this._socket_ instanceof SSLSocket) ? ((SSLSocket)this._socket_).getUseClientMode() : false;
    }

    public boolean getWantClientAuth() {
        return (this._socket_ instanceof SSLSocket) ? ((SSLSocket)this._socket_).getWantClientAuth() : false;
    }

    private void initSslContext() throws IOException {
        if(this.context == null) {
            KeyManager keyManager0 = this.getKeyManager();
            TrustManager trustManager0 = this.getTrustManager();
            this.context = SSLContextUtils.createSSLContext(this.protocol, keyManager0, trustManager0);
        }
    }

    public boolean isEndpointCheckingEnabled() {
    }

    public byte[] parseADATReply(String s) {
        return s == null ? null : Base64.decodeBase64(this.extractPrefixedData("ADAT=", s));
    }

    public long parsePBSZ(long v) throws SSLException, IOException {
    }

    @Override  // org.apache.commons.net.ftp.FTP
    public int sendCommand(String s, String s1) throws IOException {
    }

    public void setAuthValue(String s) {
        this.auth = s;
    }

    public void setEnabledCipherSuites(String[] arr_s) {
    }

    public void setEnabledProtocols(String[] arr_s) {
    }

    public void setEnabledSessionCreation(boolean z) {
    }

    public void setEndpointCheckingEnabled(boolean z) {
    }

    public void setHostnameVerifier(HostnameVerifier hostnameVerifier0) {
    }

    public void setKeyManager(KeyManager keyManager0) {
        this.keyManager = keyManager0;
    }

    public void setNeedClientAuth(boolean z) {
    }

    public void setTrustManager(TrustManager trustManager0) {
    }

    public void setUseClientMode(boolean z) {
    }

    public void setWantClientAuth(boolean z) {
    }

    protected void sslNegotiation() throws IOException {
    }
}

