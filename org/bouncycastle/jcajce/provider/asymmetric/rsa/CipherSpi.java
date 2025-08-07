package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.engines.RSABlindedEngine;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public class CipherSpi extends BaseCipherSpi {
    public static class ISO9796d1Padding extends CipherSpi {
    }

    public static class NoPadding extends CipherSpi {
    }

    public static class OAEPPadding extends CipherSpi {
    }

    public static class PKCS1v1_5Padding extends CipherSpi {
    }

    public static class PKCS1v1_5Padding_PrivateOnly extends CipherSpi {
    }

    public static class PKCS1v1_5Padding_PublicOnly extends CipherSpi {
    }

    private ByteArrayOutputStream bOut;
    private AsymmetricBlockCipher cipher;
    private AlgorithmParameters engineParams;
    private final JcaJceHelper helper;
    private AlgorithmParameterSpec paramSpec;
    private boolean privateKeyOnly;
    private boolean publicKeyOnly;

    public CipherSpi(OAEPParameterSpec oAEPParameterSpec0) {
    }

    public CipherSpi(AsymmetricBlockCipher asymmetricBlockCipher0) {
    }

    public CipherSpi(boolean z, boolean z1, AsymmetricBlockCipher asymmetricBlockCipher0) {
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineDoFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws IllegalBlockSizeException, BadPaddingException {
        if(arr_b != null) {
            this.bOut.write(arr_b, v, v1);
        }
        if((this.cipher instanceof RSABlindedEngine)) {
            if(this.bOut.size() <= this.cipher.getInputBlockSize() + 1) {
                goto label_6;
            }
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        }
        if(this.bOut.size() <= this.cipher.getInputBlockSize()) {
        label_6:
            byte[] arr_b2 = this.getOutput();
            for(int v3 = 0; v3 != arr_b2.length; ++v3) {
                arr_b1[v2 + v3] = arr_b2[v3];
            }
            return arr_b2.length;
        }
        throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
    }

    @Override  // javax.crypto.CipherSpi
    protected byte[] engineDoFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi
    public int engineGetBlockSize() {
        try {
            return this.cipher.getInputBlockSize();
        }
        catch(NullPointerException unused_ex) {
            throw new IllegalStateException("RSA Cipher not initialised");
        }
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi
    public int engineGetKeySize(Key key0) {
        if((key0 instanceof RSAPrivateKey)) {
            return ((RSAPrivateKey)key0).getModulus().bitLength();
        }
        if((key0 instanceof RSAPublicKey)) {
            return ((RSAPublicKey)key0).getModulus().bitLength();
        }
        throw new IllegalArgumentException("not an RSA key!");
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
    protected void engineInit(int v, Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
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
    }

    private void initFromSpec(OAEPParameterSpec oAEPParameterSpec0) throws NoSuchPaddingException {
    }
}

