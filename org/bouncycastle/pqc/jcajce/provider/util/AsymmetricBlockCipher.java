package org.bouncycastle.pqc.jcajce.provider.util;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;

public abstract class AsymmetricBlockCipher extends CipherSpiExt {
    protected ByteArrayOutputStream buf;
    protected int cipherTextSize;
    protected int maxPlainTextSize;
    protected AlgorithmParameterSpec paramSpec;

    protected void checkLength(int v) throws IllegalBlockSizeException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final int doFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final byte[] doFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final int getBlockSize() {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final byte[] getIV() {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final int getOutputSize(int v) {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final AlgorithmParameterSpec getParameters() {
        return this.paramSpec;
    }

    protected abstract void initCipherDecrypt(Key arg1, AlgorithmParameterSpec arg2) throws InvalidKeyException, InvalidAlgorithmParameterException;

    protected abstract void initCipherEncrypt(Key arg1, AlgorithmParameterSpec arg2, SecureRandom arg3) throws InvalidKeyException, InvalidAlgorithmParameterException;

    public final void initDecrypt(Key key0) throws InvalidKeyException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final void initDecrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    public final void initEncrypt(Key key0) throws InvalidKeyException {
    }

    public final void initEncrypt(Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    public final void initEncrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final void initEncrypt(Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    protected abstract byte[] messageDecrypt(byte[] arg1) throws IllegalBlockSizeException, BadPaddingException;

    protected abstract byte[] messageEncrypt(byte[] arg1) throws IllegalBlockSizeException, BadPaddingException;

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    protected final void setMode(String s) {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    protected final void setPadding(String s) {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final int update(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
    }

    @Override  // org.bouncycastle.pqc.jcajce.provider.util.CipherSpiExt
    public final byte[] update(byte[] arr_b, int v, int v1) {
    }
}

