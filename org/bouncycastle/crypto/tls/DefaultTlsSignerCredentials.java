package org.bouncycastle.crypto.tls;

import java.io.IOException;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class DefaultTlsSignerCredentials extends AbstractTlsSignerCredentials {
    protected Certificate certificate;
    protected TlsContext context;
    protected AsymmetricKeyParameter privateKey;
    protected SignatureAndHashAlgorithm signatureAndHashAlgorithm;
    protected TlsSigner signer;

    public DefaultTlsSignerCredentials(TlsContext tlsContext0, Certificate certificate0, AsymmetricKeyParameter asymmetricKeyParameter0) {
    }

    public DefaultTlsSignerCredentials(TlsContext tlsContext0, Certificate certificate0, AsymmetricKeyParameter asymmetricKeyParameter0, SignatureAndHashAlgorithm signatureAndHashAlgorithm0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSignerCredentials
    public byte[] generateCertificateSignature(byte[] arr_b) throws IOException {
        try {
            return TlsUtils.isTLSv12(this.context) ? this.signer.generateRawSignature(this.signatureAndHashAlgorithm, this.privateKey, arr_b) : this.signer.generateRawSignature(this.privateKey, arr_b);
        }
        catch(CryptoException cryptoException0) {
            throw new TlsFatalAlert(80, cryptoException0);
        }
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCredentials
    public Certificate getCertificate() {
        return this.certificate;
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsSignerCredentials
    public SignatureAndHashAlgorithm getSignatureAndHashAlgorithm() {
        return this.signatureAndHashAlgorithm;
    }
}

