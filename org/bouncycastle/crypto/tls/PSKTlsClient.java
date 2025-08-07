package org.bouncycastle.crypto.tls;

import java.io.IOException;

public class PSKTlsClient extends AbstractTlsClient {
    protected TlsPSKIdentity pskIdentity;

    public PSKTlsClient(TlsCipherFactory tlsCipherFactory0, TlsPSKIdentity tlsPSKIdentity0) {
    }

    public PSKTlsClient(TlsPSKIdentity tlsPSKIdentity0) {
    }

    protected TlsKeyExchange createPSKKeyExchange(int v) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public TlsAuthentication getAuthentication() throws IOException {
        throw new TlsFatalAlert(80);
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public int[] getCipherSuites() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public TlsKeyExchange getKeyExchange() throws IOException {
    }
}

