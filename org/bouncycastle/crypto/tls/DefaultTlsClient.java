package org.bouncycastle.crypto.tls;

import java.io.IOException;

public abstract class DefaultTlsClient extends AbstractTlsClient {
    public DefaultTlsClient() {
    }

    public DefaultTlsClient(TlsCipherFactory tlsCipherFactory0) {
    }

    protected TlsKeyExchange createDHEKeyExchange(int v) {
    }

    protected TlsKeyExchange createDHKeyExchange(int v) {
    }

    protected TlsKeyExchange createECDHEKeyExchange(int v) {
    }

    protected TlsKeyExchange createECDHKeyExchange(int v) {
    }

    protected TlsKeyExchange createRSAKeyExchange() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public int[] getCipherSuites() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public TlsKeyExchange getKeyExchange() throws IOException {
    }
}

