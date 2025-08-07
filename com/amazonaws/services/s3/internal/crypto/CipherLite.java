package com.amazonaws.services.s3.internal.crypto;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

class CipherLite {
    static final CipherLite NULL;
    private final Cipher cipher;
    private final int cipherMode;
    private final ContentCryptoScheme scheme;
    private final SecretKey secreteKey;

    static {
    }

    private CipherLite() {
    }

    CipherLite(com.amazonaws.services.s3.internal.crypto.CipherLite.1 cipherLite$10) {
    }

    CipherLite(Cipher cipher0, ContentCryptoScheme contentCryptoScheme0, SecretKey secretKey0, int v) {
        this.cipher = cipher0;
        this.scheme = contentCryptoScheme0;
        this.secreteKey = secretKey0;
        this.cipherMode = v;
    }

    CipherLite createAuxiliary(long v) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidAlgorithmParameterException {
        byte[] arr_b = this.cipher.getIV();
        Provider provider0 = this.cipher.getProvider();
        return this.scheme.createAuxillaryCipher(this.secreteKey, arr_b, this.cipherMode, provider0, v);
    }

    CipherLite createInverse() throws InvalidKeyException, NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidAlgorithmParameterException {
    }

    CipherLite createUsingIV(byte[] arr_b) {
        Provider provider0 = this.cipher.getProvider();
        return this.scheme.createCipherLite(this.secreteKey, arr_b, this.cipherMode, provider0);
    }

    byte[] doFinal() throws IllegalBlockSizeException, BadPaddingException {
        return this.cipher.doFinal();
    }

    byte[] doFinal(byte[] arr_b) throws IllegalBlockSizeException, BadPaddingException {
        return this.cipher.doFinal(arr_b);
    }

    byte[] doFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {
        return this.cipher.doFinal(arr_b, v, v1);
    }

    final int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    final Cipher getCipher() {
    }

    final String getCipherAlgorithm() {
        return this.cipher.getAlgorithm();
    }

    final int getCipherMode() {
    }

    final Provider getCipherProvider() {
    }

    final ContentCryptoScheme getContentCryptoScheme() {
    }

    final byte[] getIV() {
    }

    int getOutputSize(int v) {
    }

    final String getSecretKeyAlgorithm() {
    }

    long mark() {
    }

    boolean markSupported() {
    }

    CipherLite recreate() {
    }

    void reset() {
    }

    byte[] update(byte[] arr_b, int v, int v1) {
        return this.cipher.update(arr_b, v, v1);
    }

    final class com.amazonaws.services.s3.internal.crypto.CipherLite.1 extends CipherLite {
        com.amazonaws.services.s3.internal.crypto.CipherLite.1() {
            super(null);
        }

        @Override  // com.amazonaws.services.s3.internal.crypto.CipherLite
        CipherLite createAuxiliary(long v) {
        }

        @Override  // com.amazonaws.services.s3.internal.crypto.CipherLite
        CipherLite createInverse() {
            return this;
        }
    }

}

