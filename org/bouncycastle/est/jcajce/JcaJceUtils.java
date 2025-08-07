package org.bouncycastle.est.jcajce;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CRL;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Set;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.X509TrustManager;

public class JcaJceUtils {
    public static KeyManagerFactory createKeyManagerFactory(String s, String s1, KeyStore keyStore0, char[] arr_c) throws UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException {
    }

    public static X509TrustManager[] getCertPathTrustManager(Set set0, CRL[] arr_cRL) {

        final class org.bouncycastle.est.jcajce.JcaJceUtils.2 implements X509TrustManager {
            final Set val$anchors;
            final CRL[] val$revocationLists;
            final X509Certificate[] val$x509CertificateTrustAnchors;

            org.bouncycastle.est.jcajce.JcaJceUtils.2(Set set0, CRL[] arr_cRL, X509Certificate[] arr_x509Certificate) {
            }

            @Override  // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
            }

            @Override  // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
            }

            @Override  // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
            }
        }

    }

    public static X509TrustManager getTrustAllTrustManager() {

        final class org.bouncycastle.est.jcajce.JcaJceUtils.1 implements X509TrustManager {
            org.bouncycastle.est.jcajce.JcaJceUtils.1() {
                super();
            }

            @Override  // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
            }

            @Override  // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
            }

            @Override  // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
            }
        }

    }

    public static void validateServerCertUsage(X509Certificate x509Certificate0) throws CertificateException {
    }
}

