package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.engines.RSABlindedEngine;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.signers.ISO9796d2Signer;
import org.bouncycastle.crypto.util.DigestFactory;

public class ISOSignatureSpi extends SignatureSpi {
    public static class MD5WithRSAEncryption extends ISOSignatureSpi {
    }

    public static class RIPEMD160WithRSAEncryption extends ISOSignatureSpi {
    }

    public static class SHA1WithRSAEncryption extends ISOSignatureSpi {
        public SHA1WithRSAEncryption() {
            super(DigestFactory.createSHA1(), new RSABlindedEngine());
        }
    }

    public static class SHA224WithRSAEncryption extends ISOSignatureSpi {
    }

    public static class SHA256WithRSAEncryption extends ISOSignatureSpi {
    }

    public static class SHA384WithRSAEncryption extends ISOSignatureSpi {
        public SHA384WithRSAEncryption() {
            super(DigestFactory.createSHA384(), new RSABlindedEngine());
        }
    }

    public static class SHA512WithRSAEncryption extends ISOSignatureSpi {
    }

    public static class SHA512_224WithRSAEncryption extends ISOSignatureSpi {
    }

    public static class SHA512_256WithRSAEncryption extends ISOSignatureSpi {
    }

    public static class WhirlpoolWithRSAEncryption extends ISOSignatureSpi {
    }

    private ISO9796d2Signer signer;

    protected ISOSignatureSpi(Digest digest0, AsymmetricBlockCipher asymmetricBlockCipher0) {
    }

    @Override
    protected Object engineGetParameter(String s) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override
    protected void engineInitSign(PrivateKey privateKey0) throws InvalidKeyException {
        RSAKeyParameters rSAKeyParameters0 = RSAUtil.generatePrivateKeyParameter(((RSAPrivateKey)privateKey0));
        this.signer.init(true, rSAKeyParameters0);
    }

    @Override
    protected void engineInitVerify(PublicKey publicKey0) throws InvalidKeyException {
    }

    @Override
    protected void engineSetParameter(String s, Object object0) {
    }

    @Override
    protected void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec0) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override
    protected byte[] engineSign() throws SignatureException {
    }

    @Override
    protected void engineUpdate(byte b) throws SignatureException {
    }

    @Override
    protected void engineUpdate(byte[] arr_b, int v, int v1) throws SignatureException {
    }

    @Override
    protected boolean engineVerify(byte[] arr_b) throws SignatureException {
    }
}

