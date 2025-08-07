package org.bouncycastle.crypto.tls;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.DSADigestSigner;

public abstract class TlsDSASigner extends AbstractTlsSigner {
    protected abstract DSA createDSAImpl(short arg1);

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public Signer createSigner(SignatureAndHashAlgorithm signatureAndHashAlgorithm0, AsymmetricKeyParameter asymmetricKeyParameter0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public Signer createVerifyer(SignatureAndHashAlgorithm signatureAndHashAlgorithm0, AsymmetricKeyParameter asymmetricKeyParameter0) {
        return this.makeSigner(signatureAndHashAlgorithm0, false, false, asymmetricKeyParameter0);
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public byte[] generateRawSignature(SignatureAndHashAlgorithm signatureAndHashAlgorithm0, AsymmetricKeyParameter asymmetricKeyParameter0, byte[] arr_b) throws CryptoException {
        int v1;
        int v;
        Signer signer0 = this.makeSigner(signatureAndHashAlgorithm0, true, true, new ParametersWithRandom(asymmetricKeyParameter0, this.context.getSecureRandom()));
        if(signatureAndHashAlgorithm0 == null) {
            v = 16;
            v1 = 20;
        }
        else {
            v = 0;
            v1 = arr_b.length;
        }
        signer0.update(arr_b, v, v1);
        return signer0.generateSignature();
    }

    protected abstract short getSignatureAlgorithm();

    protected CipherParameters makeInitParameters(boolean z, CipherParameters cipherParameters0) {
    }

    protected Signer makeSigner(SignatureAndHashAlgorithm signatureAndHashAlgorithm0, boolean z, boolean z1, CipherParameters cipherParameters0) {
        if(signatureAndHashAlgorithm0 != null == TlsUtils.isTLSv12(this.context)) {
            if(signatureAndHashAlgorithm0 != null && signatureAndHashAlgorithm0.getSignature() != this.getSignatureAlgorithm()) {
                throw new IllegalStateException();
            }
            int v = signatureAndHashAlgorithm0 == null ? 2 : signatureAndHashAlgorithm0.getHash();
            Digest digest0 = z ? new NullDigest() : TlsUtils.createHash(((short)v));
            Signer signer0 = new DSADigestSigner(this.createDSAImpl(((short)v)), digest0);
            signer0.init(z1, this.makeInitParameters(z1, cipherParameters0));
            return signer0;
        }
        throw new IllegalStateException();
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public boolean verifyRawSignature(SignatureAndHashAlgorithm signatureAndHashAlgorithm0, byte[] arr_b, AsymmetricKeyParameter asymmetricKeyParameter0, byte[] arr_b1) throws CryptoException {
    }
}

