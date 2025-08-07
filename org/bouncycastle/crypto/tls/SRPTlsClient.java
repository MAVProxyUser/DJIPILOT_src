package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Hashtable;

public class SRPTlsClient extends AbstractTlsClient {
    protected TlsSRPGroupVerifier groupVerifier;
    protected byte[] identity;
    protected byte[] password;

    public SRPTlsClient(TlsCipherFactory tlsCipherFactory0, TlsSRPGroupVerifier tlsSRPGroupVerifier0, byte[] arr_b, byte[] arr_b1) {
    }

    public SRPTlsClient(TlsCipherFactory tlsCipherFactory0, byte[] arr_b, byte[] arr_b1) {
        this(tlsCipherFactory0, new DefaultTlsSRPGroupVerifier(), arr_b, arr_b1);
    }

    public SRPTlsClient(byte[] arr_b, byte[] arr_b1) {
        this(new DefaultTlsCipherFactory(), new DefaultTlsSRPGroupVerifier(), arr_b, arr_b1);
    }

    protected TlsKeyExchange createSRPKeyExchange(int v) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public TlsAuthentication getAuthentication() throws IOException {
        throw new TlsFatalAlert(80);
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public int[] getCipherSuites() {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsClient
    public Hashtable getClientExtensions() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsClient
    public TlsKeyExchange getKeyExchange() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsClient
    public void processServerExtensions(Hashtable hashtable0) throws IOException {
    }

    protected boolean requireSRPServerExtension() {
    }
}

