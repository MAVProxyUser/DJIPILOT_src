package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.BufferedAsymmetricBlockCipher;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.ElGamalEngine;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;

public class CipherSpi extends BaseCipherSpi {
    public static class NoPadding extends CipherSpi {
    }

    public static class PKCS1v1_5Padding extends CipherSpi {
        public PKCS1v1_5Padding() {
            super(new PKCS1Encoding(new ElGamalEngine()));
        }
    }

    private BufferedAsymmetricBlockCipher cipher;
    private AlgorithmParameters engineParams;
    private AlgorithmParameterSpec paramSpec;

    public CipherSpi(AsymmetricBlockCipher asymmetricBlockCipher0) {
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineDoFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // javax.crypto.CipherSpi
    protected byte[] engineDoFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {
        this.cipher.processBytes(arr_b, v, v1);
        return this.getOutput();
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi
    public int engineGetBlockSize() {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi
    public int engineGetKeySize(Key key0) {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi
    public int engineGetOutputSize(int v) {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi
    public AlgorithmParameters engineGetParameters() {
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineInit(int v, Key key0, AlgorithmParameters algorithmParameters0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineInit(int v, Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineInit(int v, Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi
    public void engineSetMode(String s) throws NoSuchAlgorithmException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi
    public void engineSetPadding(String s) throws NoSuchPaddingException {
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineUpdate(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
    }

    @Override  // javax.crypto.CipherSpi
    protected byte[] engineUpdate(byte[] arr_b, int v, int v1) {
    }

    private byte[] getOutput() throws BadPaddingException {

        class org.bouncycastle.jcajce.provider.asymmetric.elgamal.CipherSpi.1 extends BadPaddingException {
            final InvalidCipherTextException val$e;

            org.bouncycastle.jcajce.provider.asymmetric.elgamal.CipherSpi.1(CipherSpi cipherSpi0, String s, InvalidCipherTextException invalidCipherTextException0) {
            }

            @Override
            public Throwable getCause() {
            }
        }

    }

    private void initFromSpec(OAEPParameterSpec oAEPParameterSpec0) throws NoSuchPaddingException {
    }
}

