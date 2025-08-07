package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;

public abstract class AbstractTlsKeyExchange implements TlsKeyExchange {
    protected TlsContext context;
    protected int keyExchange;
    protected Vector supportedSignatureAlgorithms;

    protected AbstractTlsKeyExchange(int v, Vector vector0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public byte[] generateServerKeyExchange() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void init(TlsContext tlsContext0) {
        Vector vector0;
        this.context = tlsContext0;
        ProtocolVersion protocolVersion0 = tlsContext0.getClientVersion();
        if(TlsUtils.isSignatureAlgorithmsExtensionAllowed(protocolVersion0)) {
            if(this.supportedSignatureAlgorithms != null) {
                return;
            }
            switch(this.keyExchange) {
                case 16: 
                case 17: {
                    vector0 = TlsUtils.getDefaultECDSASignatureAlgorithms();
                    this.supportedSignatureAlgorithms = vector0;
                    return;
                }
                case 3: 
                case 7: 
                case 22: {
                    vector0 = TlsUtils.getDefaultDSSSignatureAlgorithms();
                    this.supportedSignatureAlgorithms = vector0;
                    return;
                }
                case 1: 
                case 5: 
                case 9: 
                case 15: 
                case 18: 
                case 19: 
                case 23: {
                    vector0 = TlsUtils.getDefaultRSASignatureAlgorithms();
                    this.supportedSignatureAlgorithms = vector0;
                    return;
                }
                case 13: 
                case 14: 
                case 21: 
                case 24: {
                    return;
                }
            }
            throw new IllegalStateException("unsupported key exchange algorithm");
        }
        if(this.supportedSignatureAlgorithms == null) {
            return;
        }
        throw new IllegalStateException("supported_signature_algorithms not allowed for " + protocolVersion0);
    }

    protected DigitallySigned parseSignature(InputStream inputStream0) throws IOException {
        DigitallySigned digitallySigned0 = DigitallySigned.parse(this.context, inputStream0);
        SignatureAndHashAlgorithm signatureAndHashAlgorithm0 = digitallySigned0.getAlgorithm();
        if(signatureAndHashAlgorithm0 != null) {
            TlsUtils.verifySupportedSignatureAlgorithm(this.supportedSignatureAlgorithms, signatureAndHashAlgorithm0);
        }
        return digitallySigned0;
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void processClientCertificate(Certificate certificate0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void processClientKeyExchange(InputStream inputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void processServerCertificate(Certificate certificate0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void processServerCredentials(TlsCredentials tlsCredentials0) throws IOException {
        this.processServerCertificate(tlsCredentials0.getCertificate());
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void processServerKeyExchange(InputStream inputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public boolean requiresServerKeyExchange() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void skipClientCredentials() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsKeyExchange
    public void skipServerKeyExchange() throws IOException {
    }
}

