package org.bouncycastle.crypto.tls;

import java.io.IOException;
import org.bouncycastle.crypto.params.DHParameters;

public abstract class DefaultTlsServer extends AbstractTlsServer {
    public DefaultTlsServer() {
    }

    public DefaultTlsServer(TlsCipherFactory tlsCipherFactory0) {
    }

    protected TlsKeyExchange createDHEKeyExchange(int v) {
    }

    protected TlsKeyExchange createDHKeyExchange(int v) {
    }

    protected TlsKeyExchange createECDHEKeyExchange(int v) {
        return new TlsECDHEKeyExchange(v, this.supportedSignatureAlgorithms, this.namedCurves, this.clientECPointFormats, this.serverECPointFormats);
    }

    protected TlsKeyExchange createECDHKeyExchange(int v) {
    }

    protected TlsKeyExchange createRSAKeyExchange() {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsServer
    protected int[] getCipherSuites() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public TlsCredentials getCredentials() throws IOException {
    }

    protected DHParameters getDHParameters() {
    }

    protected TlsSignerCredentials getDSASignerCredentials() throws IOException {
        throw new TlsFatalAlert(80);
    }

    protected TlsSignerCredentials getECDSASignerCredentials() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public TlsKeyExchange getKeyExchange() throws IOException {
    }

    protected TlsEncryptionCredentials getRSAEncryptionCredentials() throws IOException {
    }

    protected TlsSignerCredentials getRSASignerCredentials() throws IOException {
        throw new TlsFatalAlert(80);
    }
}

