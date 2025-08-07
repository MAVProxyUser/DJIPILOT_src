package com.amazonaws.services.s3.internal.crypto;

import java.security.Key;
import java.security.Provider;

class S3KeyWrapScheme {
    public static final String AES_WRAP;
    static final S3KeyWrapScheme NONE;
    public static final String RSA_ECB_OAEP_WITH_SHA256_AND_MGF1_PADDING;

    static {
    }

    String getKeyWrapAlgorithm(Key key0, Provider provider0) {
    }

    @Override
    public String toString() {
    }

    final class com.amazonaws.services.s3.internal.crypto.S3KeyWrapScheme.1 extends S3KeyWrapScheme {
        @Override  // com.amazonaws.services.s3.internal.crypto.S3KeyWrapScheme
        String getKeyWrapAlgorithm(Key key0, Provider provider0) {
            return null;
        }

        @Override  // com.amazonaws.services.s3.internal.crypto.S3KeyWrapScheme
        public String toString() {
        }
    }

}

