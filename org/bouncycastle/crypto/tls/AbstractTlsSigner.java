package org.bouncycastle.crypto.tls;

import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public abstract class AbstractTlsSigner implements TlsSigner {
    protected TlsContext context;

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public Signer createSigner(AsymmetricKeyParameter asymmetricKeyParameter0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public Signer createVerifyer(AsymmetricKeyParameter asymmetricKeyParameter0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public byte[] generateRawSignature(AsymmetricKeyParameter asymmetricKeyParameter0, byte[] arr_b) throws CryptoException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public void init(TlsContext tlsContext0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public boolean verifyRawSignature(byte[] arr_b, AsymmetricKeyParameter asymmetricKeyParameter0, byte[] arr_b1) throws CryptoException {
    }
}

