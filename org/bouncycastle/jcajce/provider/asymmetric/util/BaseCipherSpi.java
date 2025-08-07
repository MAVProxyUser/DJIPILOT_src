package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public abstract class BaseCipherSpi extends CipherSpi {
    private Class[] availableSpecs;
    protected AlgorithmParameters engineParams;
    private final JcaJceHelper helper;
    private byte[] iv;
    private int ivSize;
    protected Wrapper wrapEngine;

    protected final AlgorithmParameters createParametersInstance(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineGetBlockSize() {
    }

    @Override  // javax.crypto.CipherSpi
    protected byte[] engineGetIV() {
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineGetKeySize(Key key0) {
    }

    @Override  // javax.crypto.CipherSpi
    protected int engineGetOutputSize(int v) {
    }

    @Override  // javax.crypto.CipherSpi
    protected AlgorithmParameters engineGetParameters() {
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineSetMode(String s) throws NoSuchAlgorithmException {
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineSetPadding(String s) throws NoSuchPaddingException {
        throw new NoSuchPaddingException("Padding " + s + " unknown.");
    }

    @Override  // javax.crypto.CipherSpi
    protected Key engineUnwrap(byte[] arr_b, String s, int v) throws InvalidKeyException {

        class org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi.1 extends InvalidKeyException {
            final BadPaddingException val$e;

            org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi.1(BaseCipherSpi baseCipherSpi0, String s, BadPaddingException badPaddingException0) {
            }

            @Override
            public Throwable getCause() {
            }
        }

    }

    @Override  // javax.crypto.CipherSpi
    protected byte[] engineWrap(Key key0) throws IllegalBlockSizeException, InvalidKeyException {
        byte[] arr_b = key0.getEncoded();
        if(arr_b != null) {
            try {
                return this.wrapEngine == null ? this.engineDoFinal(arr_b, 0, arr_b.length) : this.wrapEngine.wrap(arr_b, 0, arr_b.length);
            }
            catch(BadPaddingException badPaddingException0) {
                throw new IllegalBlockSizeException(badPaddingException0.getMessage());
            }
        }
        throw new InvalidKeyException("Cannot wrap key, null encoding.");
    }
}

