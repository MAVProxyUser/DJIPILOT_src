package org.apache.commons.net.util;

import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import javax.net.ssl.KeyManager;
import javax.net.ssl.X509ExtendedKeyManager;

public final class KeyManagerUtils {
    static class ClientKeyStore {
        private final X509Certificate[] certChain;
        private final PrivateKey key;
        private final String keyAlias;

        ClientKeyStore(KeyStore keyStore0, String s, String s1) throws GeneralSecurityException {
            this.keyAlias = s;
            this.key = (PrivateKey)keyStore0.getKey(this.keyAlias, s1.toCharArray());
            Certificate[] arr_certificate = keyStore0.getCertificateChain(this.keyAlias);
            X509Certificate[] arr_x509Certificate = new X509Certificate[arr_certificate.length];
            for(int v = 0; v < arr_certificate.length; ++v) {
                arr_x509Certificate[v] = (X509Certificate)arr_certificate[v];
            }
            this.certChain = arr_x509Certificate;
        }

        final String getAlias() {
        }

        final X509Certificate[] getCertificateChain() {
            return this.certChain;
        }

        final PrivateKey getPrivateKey() {
        }
    }

    static class X509KeyManager extends X509ExtendedKeyManager {
        private final ClientKeyStore keyStore;

        X509KeyManager(ClientKeyStore keyManagerUtils$ClientKeyStore0) {
        }

        @Override  // javax.net.ssl.X509KeyManager
        public String chooseClientAlias(String[] arr_s, Principal[] arr_principal, Socket socket0) {
        }

        @Override  // javax.net.ssl.X509KeyManager
        public String chooseServerAlias(String s, Principal[] arr_principal, Socket socket0) {
        }

        @Override  // javax.net.ssl.X509KeyManager
        public X509Certificate[] getCertificateChain(String s) {
        }

        @Override  // javax.net.ssl.X509KeyManager
        public String[] getClientAliases(String s, Principal[] arr_principal) {
        }

        @Override  // javax.net.ssl.X509KeyManager
        public PrivateKey getPrivateKey(String s) {
        }

        @Override  // javax.net.ssl.X509KeyManager
        public String[] getServerAliases(String s, Principal[] arr_principal) {
        }
    }

    private static final String DEFAULT_STORE_TYPE;

    static {
    }

    public static KeyManager createClientKeyManager(File file0, String s) throws IOException, GeneralSecurityException {
    }

    public static KeyManager createClientKeyManager(File file0, String s, String s1) throws IOException, GeneralSecurityException {
    }

    public static KeyManager createClientKeyManager(String s, File file0, String s1, String s2, String s3) throws IOException, GeneralSecurityException {
        return KeyManagerUtils.createClientKeyManager(KeyManagerUtils.loadStore(s, file0, s1), s2, s3);
    }

    public static KeyManager createClientKeyManager(KeyStore keyStore0, String s, String s1) throws GeneralSecurityException {
    }

    private static String findAlias(KeyStore keyStore0) throws KeyStoreException {
        Enumeration enumeration0 = keyStore0.aliases();
        while(enumeration0.hasMoreElements()) {
            String s = (String)enumeration0.nextElement();
            if(!keyStore0.isKeyEntry(s)) {
                continue;
            }
            return s;
        }
        throw new KeyStoreException("Cannot find a private key entry");
    }

    private static KeyStore loadStore(String s, File file0, String s1) throws KeyStoreException, IOException, GeneralSecurityException {
    }
}

