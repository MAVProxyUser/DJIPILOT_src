package org.apache.commons.net.smtp;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.net.ssl.SSLContext;

public class AuthenticatingSMTPClient extends SMTPSClient {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AUTH_METHOD extends Enum {
        private static final AUTH_METHOD[] $VALUES;
        public static final enum AUTH_METHOD CRAM_MD5;
        public static final enum AUTH_METHOD LOGIN;
        public static final enum AUTH_METHOD PLAIN;
        public static final enum AUTH_METHOD XOAUTH;

        static {
        }

        private AUTH_METHOD(String s, int v) {
        }

        public static final String getAuthName(AUTH_METHOD authenticatingSMTPClient$AUTH_METHOD0) {
            if(authenticatingSMTPClient$AUTH_METHOD0.equals(AUTH_METHOD.PLAIN)) {
                return "PLAIN";
            }
            if(authenticatingSMTPClient$AUTH_METHOD0.equals(AUTH_METHOD.CRAM_MD5)) {
                return "CRAM-MD5";
            }
            if(authenticatingSMTPClient$AUTH_METHOD0.equals(AUTH_METHOD.LOGIN)) {
                return "LOGIN";
            }
            return authenticatingSMTPClient$AUTH_METHOD0.equals(AUTH_METHOD.XOAUTH) ? "XOAUTH" : null;
        }

        public static AUTH_METHOD valueOf(String s) {
        }

        public static AUTH_METHOD[] values() {
            return (AUTH_METHOD[])AUTH_METHOD.$VALUES.clone();
        }
    }

    public AuthenticatingSMTPClient() {
    }

    public AuthenticatingSMTPClient(String s) {
    }

    public AuthenticatingSMTPClient(String s, String s1) {
    }

    public AuthenticatingSMTPClient(String s, boolean z) {
    }

    public AuthenticatingSMTPClient(String s, boolean z, String s1) {
    }

    public AuthenticatingSMTPClient(boolean z, SSLContext sSLContext0) {
    }

    private String _convertToHexString(byte[] arr_b) {
    }

    public boolean auth(AUTH_METHOD authenticatingSMTPClient$AUTH_METHOD0, String s, String s1) throws IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidKeySpecException {
    }

    public int ehlo(String s) throws IOException {
    }

    public boolean elogin() throws IOException {
    }

    public boolean elogin(String s) throws IOException {
        return SMTPReply.isPositiveCompletion(this.ehlo(s));
    }

    public int[] getEnhancedReplyCode() {
    }
}

