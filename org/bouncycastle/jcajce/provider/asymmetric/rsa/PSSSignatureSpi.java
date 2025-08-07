package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.engines.RSABlindedEngine;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public class PSSSignatureSpi extends SignatureSpi {
    class NullPssDigest implements Digest {
        private ByteArrayOutputStream bOut;
        private Digest baseDigest;
        private boolean oddTime;

        public NullPssDigest(PSSSignatureSpi pSSSignatureSpi0, Digest digest0) {
        }

        @Override  // org.bouncycastle.crypto.Digest
        public int doFinal(byte[] arr_b, int v) {
        }

        @Override  // org.bouncycastle.crypto.Digest
        public String getAlgorithmName() {
        }

        public int getByteLength() {
        }

        @Override  // org.bouncycastle.crypto.Digest
        public int getDigestSize() {
        }

        @Override  // org.bouncycastle.crypto.Digest
        public void reset() {
            this.bOut.reset();
            this.baseDigest.reset();
        }

        @Override  // org.bouncycastle.crypto.Digest
        public void update(byte b) {
        }

        @Override  // org.bouncycastle.crypto.Digest
        public void update(byte[] arr_b, int v, int v1) {
            this.bOut.write(arr_b, v, v1);
        }
    }

    public static class PSSwithRSA extends PSSSignatureSpi {
    }

    public static class SHA1withRSA extends PSSSignatureSpi {
    }

    public static class SHA224withRSA extends PSSSignatureSpi {
        public SHA224withRSA() {
            super(new RSABlindedEngine(), new PSSParameterSpec("SHA-224", "MGF1", new MGF1ParameterSpec("SHA-224"), 28, 1));
        }
    }

    public static class SHA256withRSA extends PSSSignatureSpi {
    }

    public static class SHA384withRSA extends PSSSignatureSpi {
        public SHA384withRSA() {
            super(new RSABlindedEngine(), new PSSParameterSpec("SHA-384", "MGF1", new MGF1ParameterSpec("SHA-384"), 0x30, 1));
        }
    }

    public static class SHA3_224withRSA extends PSSSignatureSpi {
    }

    public static class SHA3_256withRSA extends PSSSignatureSpi {
    }

    public static class SHA3_384withRSA extends PSSSignatureSpi {
    }

    public static class SHA3_512withRSA extends PSSSignatureSpi {
    }

    public static class SHA512_224withRSA extends PSSSignatureSpi {
    }

    public static class SHA512_256withRSA extends PSSSignatureSpi {
    }

    public static class SHA512withRSA extends PSSSignatureSpi {
    }

    public static class nonePSS extends PSSSignatureSpi {
    }

    private Digest contentDigest;
    private AlgorithmParameters engineParams;
    private final JcaJceHelper helper;
    private boolean isRaw;
    private Digest mgfDigest;
    private PSSParameterSpec originalSpec;
    private PSSParameterSpec paramSpec;
    private PSSSigner pss;
    private int saltLength;
    private AsymmetricBlockCipher signer;
    private byte trailer;

    protected PSSSignatureSpi(AsymmetricBlockCipher asymmetricBlockCipher0, PSSParameterSpec pSSParameterSpec0) {
    }

    protected PSSSignatureSpi(AsymmetricBlockCipher asymmetricBlockCipher0, PSSParameterSpec pSSParameterSpec0, boolean z) {
    }

    @Override
    protected Object engineGetParameter(String s) {
    }

    @Override
    protected AlgorithmParameters engineGetParameters() {
    }

    @Override
    protected void engineInitSign(PrivateKey privateKey0) throws InvalidKeyException {
    }

    @Override
    protected void engineInitSign(PrivateKey privateKey0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    @Override
    protected void engineInitVerify(PublicKey publicKey0) throws InvalidKeyException {
        if((publicKey0 instanceof RSAPublicKey)) {
            this.pss = new PSSSigner(this.signer, this.contentDigest, this.mgfDigest, this.saltLength, this.trailer);
            this.pss.init(false, RSAUtil.generatePublicKeyParameter(((RSAPublicKey)publicKey0)));
            return;
        }
        throw new InvalidKeyException("Supplied key is not a RSAPublicKey instance");
    }

    @Override
    protected void engineSetParameter(String s, Object object0) {
    }

    @Override
    protected void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidAlgorithmParameterException {
    }

    @Override
    protected byte[] engineSign() throws SignatureException {
    }

    @Override
    protected void engineUpdate(byte b) throws SignatureException {
        this.pss.update(b);
    }

    @Override
    protected void engineUpdate(byte[] arr_b, int v, int v1) throws SignatureException {
    }

    @Override
    protected boolean engineVerify(byte[] arr_b) throws SignatureException {
    }

    private byte getTrailer(int v) {
    }

    private void setupContentDigest() {
    }
}

