package org.apache.commons.net.imap;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.net.ssl.SSLContext;

public class AuthenticatingIMAPClient extends IMAPSClient {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AUTH_METHOD extends Enum {
        private static final AUTH_METHOD[] $VALUES;
        public static final enum AUTH_METHOD CRAM_MD5;
        public static final enum AUTH_METHOD LOGIN;
        public static final enum AUTH_METHOD PLAIN;
        public static final enum AUTH_METHOD XOAUTH;
        private final String authName;

        static {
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

    public AuthenticatingIMAPClient() {
    }

    public AuthenticatingIMAPClient(String s) {
    }

    public AuthenticatingIMAPClient(String s, boolean z) {
    }

    public AuthenticatingIMAPClient(String s, boolean z, SSLContext sSLContext0) {
    }

    public AuthenticatingIMAPClient(SSLContext sSLContext0) {
    }

    public AuthenticatingIMAPClient(boolean z) {
    }

    public AuthenticatingIMAPClient(boolean z, SSLContext sSLContext0) {
    }

    private String _convertToHexString(byte[] arr_b) {
    }

    public boolean auth(AUTH_METHOD authenticatingIMAPClient$AUTH_METHOD0, String s, String s1) throws IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidKeySpecException {
    }

    public boolean authenticate(AUTH_METHOD authenticatingIMAPClient$AUTH_METHOD0, String s, String s1) throws IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidKeySpecException {
    }

    class org.apache.commons.net.imap.AuthenticatingIMAPClient.1 {
        static final int[] $SwitchMap$org$apache$commons$net$imap$AuthenticatingIMAPClient$AUTH_METHOD;

        static {
        }
    }

}

