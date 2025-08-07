package org.bouncycastle.pqc.jcajce.provider.util;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.ShortBufferException;

public abstract class AsymmetricHybridCipher extends CipherSpiExt {
    protected AlgorithmParameterSpec paramSpec;

    protected abstract int decryptOutputSize(int arg1);

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final int doFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException, BadPaddingException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public abstract byte[] doFinal(byte[] arg1, int arg2, int arg3) throws BadPaddingException;

    protected abstract int encryptOutputSize(int arg1);

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final int getBlockSize() {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final byte[] getIV() {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final int getOutputSize(int v) {
        return this.opMode == 1 ? this.encryptOutputSize(v) : this.decryptOutputSize(v);
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final AlgorithmParameterSpec getParameters() {
    }

    protected abstract void initCipherDecrypt(Key arg1, AlgorithmParameterSpec arg2) throws InvalidKeyException, InvalidAlgorithmParameterException;

    protected abstract void initCipherEncrypt(Key arg1, AlgorithmParameterSpec arg2, SecureRandom arg3) throws InvalidKeyException, InvalidAlgorithmParameterException;

    public final void initDecrypt(Key key0) throws InvalidKeyException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final void initDecrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    public final void initEncrypt(Key key0) throws InvalidKeyException {
        try {
            this.initEncrypt(key0, null, new SecureRandom());
            return;
        }
        catch(InvalidAlgorithmParameterException unused_ex) {
            throw new InvalidParameterException("This cipher needs algorithm parameters for initialization (cannot be null).");
        }
    }

    public final void initEncrypt(Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    public final void initEncrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final void initEncrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    protected final void setMode(String s) {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    protected final void setPadding(String s) {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final int update(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public abstract byte[] update(byte[] arg1, int arg2, int arg3);
}

