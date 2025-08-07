package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.Digest;

public class SignatureSpi extends java.security.SignatureSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    private static byte[] DEFAULT_SBOX;
    private Digest digest;
    private DSA signer;

    static {
    }

    @Override
    protected Object engineGetParameter(String s) {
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
        byte[] arr_b = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(arr_b, 0);
        try {
            BigInteger[] arr_bigInteger = this.signer.generateSignature(arr_b);
            byte[] arr_b1 = arr_bigInteger[0].toByteArray();
            byte[] arr_b2 = arr_bigInteger[1].toByteArray();
            int v = arr_b1.length > arr_b2.length ? arr_b1.length : arr_b2.length;
            byte[] arr_b3 = new byte[v * 2];
            System.arraycopy(arr_b2, 0, arr_b3, arr_b3.length / 2 - arr_b2.length, arr_b2.length);
            System.arraycopy(arr_b1, 0, arr_b3, arr_b3.length - arr_b1.length, arr_b1.length);
            return new DEROctetString(arr_b3).getEncoded();
        }
        catch(Exception exception0) {
            throw new SignatureException(exception0.toString());
        }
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

    byte[] expandSbox(byte[] arr_b) {
    }
}

