package org.bouncycastle.crypto.tls;

import java.io.IOException;
import org.bouncycastle.crypto.params.DHParameters;

public class PSKTlsServer extends AbstractTlsServer {
    protected TlsPSKIdentityManager pskIdentityManager;

    public PSKTlsServer(TlsCipherFactory tlsCipherFactory0, TlsPSKIdentityManager tlsPSKIdentityManager0) {
        super(tlsCipherFactory0);
        this.pskIdentityManager = tlsPSKIdentityManager0;
    }

    public PSKTlsServer(TlsPSKIdentityManager tlsPSKIdentityManager0) {
    }

    protected TlsKeyExchange createPSKKeyExchange(int v) {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsServer
    protected int[] getCipherSuites() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public TlsCredentials getCredentials() throws IOException {
    }

    protected DHParameters getDHParameters() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public TlsKeyExchange getKeyExchange() throws IOException {
    }

    protected TlsEncryptionCredentials getRSAEncryptionCredentials() throws IOException {
        throw new TlsFatalAlert(80);
    }
}

