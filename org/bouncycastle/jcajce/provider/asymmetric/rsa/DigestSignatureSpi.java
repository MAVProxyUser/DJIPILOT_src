package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.RIPEMD160Digest;
import org.bouncycastle.crypto.digests.RIPEMD256Digest;
import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.RSABlindedEngine;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.util.Arrays;

public class DigestSignatureSpi extends SignatureSpi {
    public static class MD2 extends DigestSignatureSpi {
    }

    public static class MD4 extends DigestSignatureSpi {
    }

    public static class MD5 extends DigestSignatureSpi {
    }

    public static class RIPEMD128 extends DigestSignatureSpi {
    }

    public static class RIPEMD160 extends DigestSignatureSpi {
        public RIPEMD160() {
            RIPEMD160Digest rIPEMD160Digest0 = new RIPEMD160Digest();
            PKCS1Encoding pKCS1Encoding0 = new PKCS1Encoding(new RSABlindedEngine());
            super(TeleTrusTObjectIdentifiers.ripemd160, rIPEMD160Digest0, pKCS1Encoding0);
        }
    }

    public static class RIPEMD256 extends DigestSignatureSpi {
        public RIPEMD256() {
            RIPEMD256Digest rIPEMD256Digest0 = new RIPEMD256Digest();
            PKCS1Encoding pKCS1Encoding0 = new PKCS1Encoding(new RSABlindedEngine());
            super(TeleTrusTObjectIdentifiers.ripemd256, rIPEMD256Digest0, pKCS1Encoding0);
        }
    }

    public static class SHA1 extends DigestSignatureSpi {
    }

    public static class SHA224 extends DigestSignatureSpi {
    }

    public static class SHA256 extends DigestSignatureSpi {
    }

    public static class SHA384 extends DigestSignatureSpi {
    }

    public static class SHA3_224 extends DigestSignatureSpi {
        public SHA3_224() {
            Digest digest0 = DigestFactory.createSHA3_224();
            PKCS1Encoding pKCS1Encoding0 = new PKCS1Encoding(new RSABlindedEngine());
            super(NISTObjectIdentifiers.id_sha3_224, digest0, pKCS1Encoding0);
        }
    }

    public static class SHA3_256 extends DigestSignatureSpi {
        public SHA3_256() {
            Digest digest0 = DigestFactory.createSHA3_256();
            PKCS1Encoding pKCS1Encoding0 = new PKCS1Encoding(new RSABlindedEngine());
            super(NISTObjectIdentifiers.id_sha3_256, digest0, pKCS1Encoding0);
        }
    }

    public static class SHA3_384 extends DigestSignatureSpi {
    }

    public static class SHA3_512 extends DigestSignatureSpi {
    }

    public static class SHA512 extends DigestSignatureSpi {
        public SHA512() {
            Digest digest0 = DigestFactory.createSHA512();
            PKCS1Encoding pKCS1Encoding0 = new PKCS1Encoding(new RSABlindedEngine());
            super(NISTObjectIdentifiers.id_sha512, digest0, pKCS1Encoding0);
        }
    }

    public static class SHA512_224 extends DigestSignatureSpi {
    }

    public static class SHA512_256 extends DigestSignatureSpi {
    }

    public static class noneRSA extends DigestSignatureSpi {
    }

    private AlgorithmIdentifier algId;
    private AsymmetricBlockCipher cipher;
    private Digest digest;

    protected DigestSignatureSpi(ASN1ObjectIdentifier aSN1ObjectIdentifier0, Digest digest0, AsymmetricBlockCipher asymmetricBlockCipher0) {
    }

    protected DigestSignatureSpi(Digest digest0, AsymmetricBlockCipher asymmetricBlockCipher0) {
        this.digest = digest0;
        this.cipher = asymmetricBlockCipher0;
        this.algId = null;
    }

    private byte[] derEncode(byte[] arr_b) throws IOException {
    }

    @Override
    protected Object engineGetParameter(String s) {
        return null;
    }

    @Override
    protected AlgorithmParameters engineGetParameters() {
    }

    @Override
    protected void engineInitSign(PrivateKey privateKey0) throws InvalidKeyException {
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
        byte[] arr_b3;
        byte[] arr_b2;
        byte[] arr_b1 = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(arr_b1, 0);
        try {
            arr_b2 = this.cipher.processBlock(arr_b, 0, arr_b.length);
            arr_b3 = this.derEncode(arr_b1);
        }
        catch(Exception unused_ex) {
            return false;
        }
        if(arr_b2.length == arr_b3.length) {
            return Arrays.constantTimeAreEqual(arr_b2, arr_b3);
        }
        if(arr_b2.length == arr_b3.length - 2) {
            int v = arr_b2.length - arr_b1.length - 2;
            int v1 = arr_b3.length - arr_b1.length - 2;
            arr_b3[1] = (byte)(arr_b3[1] - 2);
            arr_b3[3] = (byte)(arr_b3[3] - 2);
            int v3 = 0;
            for(int v2 = 0; v2 < arr_b1.length; ++v2) {
                v3 |= arr_b2[v + v2] ^ arr_b3[v1 + v2];
            }
            for(int v4 = 0; v4 < v; ++v4) {
                v3 |= arr_b2[v4] ^ arr_b3[v4];
            }
            return v3 == 0;
        }
        return false;
    }

    private String getType(Object object0) {
        return object0 == null ? null : object0.getClass().getName();
    }
}

