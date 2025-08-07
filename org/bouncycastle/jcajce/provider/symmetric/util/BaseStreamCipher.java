package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class BaseStreamCipher extends BaseWrapCipher implements PBE {
    private Class[] availableSpecs;
    private StreamCipher cipher;
    private int digest;
    private int ivLength;
    private ParametersWithIV ivParam;
    private int keySizeInBits;
    private String pbeAlgorithm;
    private PBEParameterSpec pbeSpec;

    protected BaseStreamCipher(StreamCipher streamCipher0, int v) {
    }

    protected BaseStreamCipher(StreamCipher streamCipher0, int v, int v1, int v2) {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected int engineDoFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException {
        if(v2 + v1 <= arr_b1.length) {
            if(v1 != 0) {
                this.cipher.processBytes(arr_b, v, v1, arr_b1, v2);
            }
            this.cipher.reset();
            return v1;
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected byte[] engineDoFinal(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected int engineGetBlockSize() {
        return 0;
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected byte[] engineGetIV() {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected int engineGetKeySize(Key key0) {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected int engineGetOutputSize(int v) {
        return v;
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected AlgorithmParameters engineGetParameters() {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected void engineInit(int v, Key key0, AlgorithmParameters algorithmParameters0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected void engineInit(int v, Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
        try {
            this.engineInit(v, key0, ((AlgorithmParameterSpec)0), secureRandom0);
            return;
        }
        catch(InvalidAlgorithmParameterException invalidAlgorithmParameterException0) {
            throw new InvalidKeyException(invalidAlgorithmParameterException0.getMessage());
        }
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected void engineInit(int v, Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected void engineSetMode(String s) throws NoSuchAlgorithmException {
        if(s.equalsIgnoreCase("ECB")) {
            return;
        }
        throw new NoSuchAlgorithmException("can\'t support mode " + s);
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected void engineSetPadding(String s) throws NoSuchPaddingException {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected int engineUpdate(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected byte[] engineUpdate(byte[] arr_b, int v, int v1) {
    }
}

