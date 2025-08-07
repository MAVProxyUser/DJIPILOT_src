package org.bouncycastle.crypto.tls;

import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class TlsRSASigner extends AbstractTlsSigner {
    protected AsymmetricBlockCipher createRSAImpl() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public Signer createSigner(SignatureAndHashAlgorithm signatureAndHashAlgorithm0, AsymmetricKeyParameter asymmetricKeyParameter0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public Signer createVerifyer(SignatureAndHashAlgorithm signatureAndHashAlgorithm0, AsymmetricKeyParameter asymmetricKeyParameter0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public byte[] generateRawSignature(SignatureAndHashAlgorithm signatureAndHashAlgorithm0, AsymmetricKeyParameter asymmetricKeyParameter0, byte[] arr_b) throws CryptoException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public boolean isValidPublicKey(AsymmetricKeyParameter asymmetricKeyParameter0) {
    }

    protected Signer makeSigner(SignatureAndHashAlgorithm signatureAndHashAlgorithm0, boolean z, boolean z1, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public boolean verifyRawSignature(SignatureAndHashAlgorithm signatureAndHashAlgorithm0, byte[] arr_b, AsymmetricKeyParameter asymmetricKeyParameter0, byte[] arr_b1) throws CryptoException {
    }
}

