package org.bouncycastle.pqc.jcajce.provider.sphincs;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.sphincs.SPHINCS256Signer;

public class SignatureSpi extends java.security.SignatureSpi {
    public static class withSha3_512 extends SignatureSpi {
    }

    public static class withSha512 extends SignatureSpi {
    }

    private Digest digest;
    private SecureRandom random;
    private SPHINCS256Signer signer;

    protected SignatureSpi(Digest digest0, SPHINCS256Signer sPHINCS256Signer0) {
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
        return this.signer.verifySignature(arr_b1, arr_b);
    }
}

