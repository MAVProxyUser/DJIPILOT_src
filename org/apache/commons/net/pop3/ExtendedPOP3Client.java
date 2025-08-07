package org.apache.commons.net.pop3;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

public class ExtendedPOP3Client extends POP3SClient {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AUTH_METHOD extends Enum {
        private static final AUTH_METHOD[] $VALUES;
        public static final enum AUTH_METHOD CRAM_MD5;
        public static final enum AUTH_METHOD PLAIN;
        private final String methodName;

        static {
            AUTH_METHOD.PLAIN = new AUTH_METHOD("PLAIN", 0, "PLAIN");
            AUTH_METHOD.CRAM_MD5 = new AUTH_METHOD("CRAM_MD5", 1, "CRAM-MD5");
            AUTH_METHOD.$VALUES = new AUTH_METHOD[]{AUTH_METHOD.PLAIN, AUTH_METHOD.CRAM_MD5};
        }

        private AUTH_METHOD(String s, int v, String s1) {
        }

        public final String getAuthName() {
        }

        public static AUTH_METHOD valueOf(String s) {
        }

        public static AUTH_METHOD[] values() {
        }
    }

    private String _convertToHexString(byte[] arr_b) {
    }

    public boolean auth(AUTH_METHOD extendedPOP3Client$AUTH_METHOD0, String s, String s1) throws IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidKeySpecException {
    }

    class org.apache.commons.net.pop3.ExtendedPOP3Client.1 {
        static final int[] $SwitchMap$org$apache$commons$net$pop3$ExtendedPOP3Client$AUTH_METHOD;

        static {
        }
    }

}

