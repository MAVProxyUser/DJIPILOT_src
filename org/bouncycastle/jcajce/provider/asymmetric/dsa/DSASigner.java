package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.crypto.signers.HMacDSAKCalculator;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner extends SignatureSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    public static class detDSA224 extends DSASigner {
    }

    public static class detDSA256 extends DSASigner {
    }

    public static class detDSA384 extends DSASigner {
        public detDSA384() {
            super(DigestFactory.createSHA384(), new org.bouncycastle.crypto.signers.DSASigner(new HMacDSAKCalculator(DigestFactory.createSHA384())));
        }
    }

    public static class detDSA512 extends DSASigner {
    }

    public static class detDSA extends DSASigner {
    }

    public static class detDSASha3_224 extends DSASigner {
    }

    public static class detDSASha3_256 extends DSASigner {
    }

    public static class detDSASha3_384 extends DSASigner {
    }

    public static class detDSASha3_512 extends DSASigner {
        public detDSASha3_512() {
            super(DigestFactory.createSHA3_512(), new org.bouncycastle.crypto.signers.DSASigner(new HMacDSAKCalculator(DigestFactory.createSHA3_512())));
        }
    }

    public static class dsa224 extends DSASigner {
    }

    public static class dsa256 extends DSASigner {
    }

    public static class dsa384 extends DSASigner {
    }

    public static class dsa512 extends DSASigner {
    }

    public static class dsaSha3_224 extends DSASigner {
    }

    public static class dsaSha3_256 extends DSASigner {
    }

    public static class dsaSha3_384 extends DSASigner {
    }

    public static class dsaSha3_512 extends DSASigner {
    }

    public static class noneDSA extends DSASigner {
        public noneDSA() {
            super(new NullDigest(), new org.bouncycastle.crypto.signers.DSASigner());
        }
    }

    public static class stdDSA extends DSASigner {
    }

    private Digest digest;
    private SecureRandom random;
    private DSA signer;

    protected DSASigner(Digest digest0, DSA dSA0) {
    }

    private BigInteger[] derDecode(byte[] arr_b) throws IOException {
    }

    private byte[] derEncode(BigInteger bigInteger0, BigInteger bigInteger1) throws IOException {
        return new DERSequence(new ASN1Integer[]{new ASN1Integer(bigInteger0), new ASN1Integer(bigInteger1)}).getEncoded("DER");
    }

    @Override
    protected Object engineGetParameter(String s) {
    }

    @Override
    protected void engineInitSign(PrivateKey privateKey0) throws InvalidKeyException {
    }

    @Override
    protected void engineInitSign(PrivateKey privateKey0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    @Override
    protected void engineInitVerify(PublicKey publicKey0) throws InvalidKeyException {
    }

    @Override
    protected void engineSetParameter(String s, Object object0) {
    }

    @Override
    protected void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec0) {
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
        byte[] arr_b1 = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(arr_b1, 0);
        try {
            BigInteger[] arr_bigInteger = this.derDecode(arr_b);
            return this.signer.verifySignature(arr_b1, arr_bigInteger[0], arr_bigInteger[1]);
        }
        catch(Exception unused_ex) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }
}

