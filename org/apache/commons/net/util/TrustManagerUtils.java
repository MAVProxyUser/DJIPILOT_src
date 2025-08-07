package org.apache.commons.net.util;

import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

public final class TrustManagerUtils {
    static class TrustManager implements X509TrustManager {
        private final boolean checkServerValidity;

        TrustManager(boolean z) {
            this.checkServerValidity = z;
        }

        @Override  // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] arr_x509Certificate, String s) {
        }

        @Override  // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
        }

        @Override  // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
        }
    }

    private static final X509TrustManager ACCEPT_ALL;
    private static final X509TrustManager CHECK_SERVER_VALIDITY;
    private static final X509Certificate[] EMPTY_X509CERTIFICATE_ARRAY;

    static {
    }

    static X509Certificate[] access$000() {
    }

    public static X509TrustManager getAcceptAllTrustManager() {
    }

    public static X509TrustManager getDefaultTrustManager(KeyStore keyStore0) throws GeneralSecurityException {
    }

    public static X509TrustManager getValidateServerCertificateTrustManager() {
    }
}

