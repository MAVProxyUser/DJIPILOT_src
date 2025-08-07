package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Hashtable;

public class SRPTlsServer extends AbstractTlsServer {
    protected TlsSRPLoginParameters loginParameters;
    protected byte[] srpIdentity;
    protected TlsSRPIdentityManager srpIdentityManager;

    public SRPTlsServer(TlsCipherFactory tlsCipherFactory0, TlsSRPIdentityManager tlsSRPIdentityManager0) {
    }

    public SRPTlsServer(TlsSRPIdentityManager tlsSRPIdentityManager0) {
    }

    protected TlsKeyExchange createSRPKeyExchange(int v) {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsServer
    protected int[] getCipherSuites() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public TlsCredentials getCredentials() throws IOException {
    }

    protected TlsSignerCredentials getDSASignerCredentials() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsServer
    public TlsKeyExchange getKeyExchange() throws IOException {
    }

    protected TlsSignerCredentials getRSASignerCredentials() throws IOException {
        throw new TlsFatalAlert(80);
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsServer
    public int getSelectedCipherSuite() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsServer
    public void processClientExtensions(Hashtable hashtable0) throws IOException {
    }
}

