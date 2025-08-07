package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.services.s3.model.CryptoMode;
import java.security.SecureRandom;

final class S3CryptoScheme {
    static final String AES;
    static final String RSA;
    private static final SecureRandom SRAND;
    private final ContentCryptoScheme contentCryptoScheme;
    private final S3KeyWrapScheme kwScheme;

    static {
    }

    S3CryptoScheme(ContentCryptoScheme contentCryptoScheme0) {
    }

    private S3CryptoScheme(ContentCryptoScheme contentCryptoScheme0, S3KeyWrapScheme s3KeyWrapScheme0) {
    }

    static S3CryptoScheme from(CryptoMode cryptoMode0) {
    }

    ContentCryptoScheme getContentCryptoScheme() {
    }

    S3KeyWrapScheme getKeyWrapScheme() {
    }

    SecureRandom getSecureRandom() {
    }

    static boolean isAesGcm(String s) {
    }

    class com.amazonaws.services.s3.internal.crypto.S3CryptoScheme.1 {
        static final int[] $SwitchMap$com$amazonaws$services$s3$model$CryptoMode;

        static {
        }
    }

}

