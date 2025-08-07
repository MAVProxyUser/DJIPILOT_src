package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.logging.Log;
import java.security.Provider;
import java.security.Security;

// Possible obfuscator helper class
public class CryptoRuntime {
    static final class AesGcm {
        static boolean access$000(Provider provider0) {
        }

        private static boolean check(Provider provider0) {
        }
    }

    static final class RsaEcbOaepWithSHA256AndMGF1Padding {
        static boolean access$100(Provider provider0) {
        }

        private static boolean check(Provider provider0) {
        }
    }

    private static final String BC_PROVIDER_FQCN;
    static final String BOUNCY_CASTLE_PROVIDER;
    private static final Log LOGGER;

    static {
    }

    public static void enableBouncyCastle() {
    }

    public static boolean isAesGcmAvailable(Provider provider0) {
        if(provider0 == null) {
            provider0 = Security.getProvider("BC");
        }
        return AesGcm.access$000(provider0);
    }

    public static boolean isBouncyCastleAvailable() {
    }

    static boolean isRsaKeyWrapAvailable(Provider provider0) {
    }
}

