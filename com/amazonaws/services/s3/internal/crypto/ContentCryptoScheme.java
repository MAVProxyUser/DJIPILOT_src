package com.amazonaws.services.s3.internal.crypto;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

abstract class ContentCryptoScheme {
    static final ContentCryptoScheme AES_CBC;
    static final ContentCryptoScheme AES_CTR;
    static final ContentCryptoScheme AES_GCM;
    private static final int BYTE_SIZE;
    private static final int CBC_SHIFT_VALUE;
    private static final int DEFAULT_BIT_COUNTER;
    private static final int DEFAULT_RIGHTMOST_BIT_START;
    private static final int GCM_SHIFT_VALUE;
    private static final int LONG_BYTE_SIZE;
    private static final long LONG_VALUE;
    static final long MAX_CBC_BYTES;
    static final long MAX_CTR_BYTES;
    static final long MAX_GCM_BLOCKS;
    static final long MAX_GCM_BYTES;

    static {
    }

    byte[] adjustIV(byte[] arr_b, long v) {
        return arr_b;
    }

    CipherLite createAuxillaryCipher(SecretKey secretKey0, byte[] arr_b, int v, Provider provider0, long v1) throws NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException {
    }

    CipherLite createCipherLite(SecretKey secretKey0, byte[] arr_b, int v) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidAlgorithmParameterException {
        return this.createCipherLite(secretKey0, arr_b, v, null);
    }

    CipherLite createCipherLite(SecretKey secretKey0, byte[] arr_b, int v, Provider provider0) {
    }

    static ContentCryptoScheme fromCEKAlgo(String s) {
    }

    static ContentCryptoScheme fromCEKAlgo(String s, boolean z) {
    }

    abstract int getBlockSizeInBytes();

    abstract String getCipherAlgorithm();

    abstract int getIVLengthInBytes();

    abstract String getKeyGeneratorAlgorithm();

    abstract int getKeyLengthInBits();

    final String getKeySpec() {
    }

    abstract long getMaxPlaintextSize();

    String getSpecificCipherProvider() {
    }

    int getTagLengthInBits() {
    }

    static byte[] incrementBlocks(byte[] arr_b, long v) {
    }

    protected CipherLite newCipherLite(Cipher cipher0, SecretKey secretKey0, int v) {
    }

    @Override
    public String toString() {
        return "cipherAlgo=" + this.getCipherAlgorithm() + ", blockSizeInBytes=" + this.getBlockSizeInBytes() + ", ivLengthInBytes=" + this.getIVLengthInBytes() + ", keyGenAlgo=" + this.getKeyGeneratorAlgorithm() + ", keyLengthInBits=" + this.getKeyLengthInBits() + ", specificProvider=" + this.getSpecificCipherProvider() + ", tagLengthInBits=" + this.getTagLengthInBits();
    }
}

