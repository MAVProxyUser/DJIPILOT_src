package org.bouncycastle.pqc.jcajce.provider.util;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;

public abstract class CipherSpiExt extends CipherSpi {
    public static final int DECRYPT_MODE;
    public static final int ENCRYPT_MODE;
    protected int opMode;

    public abstract int doFinal(byte[] arg1, int arg2, int arg3, byte[] arg4, int arg5) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException;

    public final byte[] doFinal() throws IllegalBlockSizeException, BadPaddingException {
    }

    public final byte[] doFinal(byte[] arr_b) throws IllegalBlockSizeException, BadPaddingException {
    }

    public abstract byte[] doFinal(byte[] arg1, int arg2, int arg3) throws IllegalBlockSizeException, BadPaddingException;

    @Override  // javax.crypto.CipherSpi
    protected final int engineDoFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // javax.crypto.CipherSpi
    protected final byte[] engineDoFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // javax.crypto.CipherSpi
    protected final int engineGetBlockSize() {
    }

    @Override  // javax.crypto.CipherSpi
    protected final byte[] engineGetIV() {
    }

    @Override  // javax.crypto.CipherSpi
    protected final int engineGetKeySize(Key key0) throws InvalidKeyException {
    }

    @Override  // javax.crypto.CipherSpi
    protected final int engineGetOutputSize(int v) {
    }

    @Override  // javax.crypto.CipherSpi
    protected final AlgorithmParameters engineGetParameters() {
    }

    @Override  // javax.crypto.CipherSpi
    protected final void engineInit(int v, Key key0, AlgorithmParameters algorithmParameters0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // javax.crypto.CipherSpi
    protected final void engineInit(int v, Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineInit(int v, Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // javax.crypto.CipherSpi
    protected final void engineSetMode(String s) throws NoSuchAlgorithmException {
        this.setMode(s);
    }

    @Override  // javax.crypto.CipherSpi
    protected final void engineSetPadding(String s) throws NoSuchPaddingException {
    }

    @Override  // javax.crypto.CipherSpi
    protected final int engineUpdate(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException {
        return this.update(arr_b, v, v1, arr_b1, v2);
    }

    @Override  // javax.crypto.CipherSpi
    protected final byte[] engineUpdate(byte[] arr_b, int v, int v1) {
    }

    public abstract int getBlockSize();

    public abstract byte[] getIV();

    public abstract int getKeySize(Key arg1) throws InvalidKeyException;

    public abstract String getName();

    public abstract int getOutputSize(int arg1);

    public abstract AlgorithmParameterSpec getParameters();

    public abstract void initDecrypt(Key arg1, AlgorithmParameterSpec arg2) throws InvalidKeyException, InvalidAlgorithmParameterException;

    public abstract void initEncrypt(Key arg1, AlgorithmParameterSpec arg2, SecureRandom arg3) throws InvalidKeyException, InvalidAlgorithmParameterException;

    protected abstract void setMode(String arg1) throws NoSuchAlgorithmException;

    protected abstract void setPadding(String arg1) throws NoSuchPaddingException;

    public abstract int update(byte[] arg1, int arg2, int arg3, byte[] arg4, int arg5) throws ShortBufferException;

    public final byte[] update(byte[] arr_b) {
    }

    public abstract byte[] update(byte[] arg1, int arg2, int arg3);
}

