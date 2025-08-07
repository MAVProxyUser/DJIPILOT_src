package com.amazonaws.services.s3.internal.crypto;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

class AesGcm extends ContentCryptoScheme {
    private static final int DEFAULT_BLOCK_SIZE_IN_BYTES;
    private static final int DEFAULT_IV_LENGTH_IN_BYTES;
    private static final int DEFAULT_KEY_LENGTH_IN_BITS;
    private static final int DEFAULT_TAG_LENGTH_IN_BITS;

    @Override  // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    CipherLite createAuxillaryCipher(SecretKey secretKey0, byte[] arr_b, int v, Provider provider0, long v1) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidAlgorithmParameterException {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    int getBlockSizeInBytes() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    String getCipherAlgorithm() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    int getIVLengthInBytes() {
        return 12;
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    String getKeyGeneratorAlgorithm() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    int getKeyLengthInBits() {
        return 0x100;
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    long getMaxPlaintextSize() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    String getSpecificCipherProvider() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    int getTagLengthInBits() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme
    protected CipherLite newCipherLite(Cipher cipher0, SecretKey secretKey0, int v) {
    }
}

