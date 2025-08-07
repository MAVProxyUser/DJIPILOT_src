package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;

public class KeyAgreementSpi extends BaseAgreementSpi {
    public static class DHwithRFC2631KDF extends KeyAgreementSpi {
    }

    private static final BigInteger ONE;
    private static final BigInteger TWO;
    private BigInteger g;
    private BigInteger p;
    private BigInteger result;
    private BigInteger x;

    static {
    }

    public KeyAgreementSpi() {
    }

    public KeyAgreementSpi(String s, DerivationFunction derivationFunction0) {
        super(s, derivationFunction0);
    }

    protected byte[] bigIntToBytes(BigInteger bigInteger0) {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public byte[] calcSecret() {
    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected Key engineDoPhase(Key key0, boolean z) throws InvalidKeyException, IllegalStateException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public int engineGenerateSecret(byte[] arr_b, int v) throws IllegalStateException, ShortBufferException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public SecretKey engineGenerateSecret(String s) throws NoSuchAlgorithmException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public byte[] engineGenerateSecret() throws IllegalStateException {
    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected void engineInit(Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected void engineInit(Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }
}

