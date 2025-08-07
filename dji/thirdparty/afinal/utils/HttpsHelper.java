package dji.thirdparty.afinal.utils;

import android.os.Build.VERSION;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.SSLSocketFactory;

public class HttpsHelper {
    static final class DJISSLSocketFactory extends SSLSocketFactory {
        static final HostnameVerifier hostnameVerifier;
        private KeyStore mKeystore;
        private SSLContext mSslContext;

        static {
        }

        public DJISSLSocketFactory(KeyStore keyStore0) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        }

        @Override  // org.apache.http.conn.ssl.SSLSocketFactory
        public Socket createSocket() throws IOException {
        }

        @Override  // org.apache.http.conn.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket0, String s, int v, boolean z) throws IOException {
        }
    }

    static final class DJISSLSocketFactoryJavaX extends javax.net.ssl.SSLSocketFactory {
        final javax.net.ssl.SSLSocketFactory delegate;

        public DJISSLSocketFactoryJavaX(javax.net.ssl.SSLSocketFactory sSLSocketFactory0) {
        }

        @Override  // javax.net.SocketFactory
        public Socket createSocket(String s, int v) throws IOException {
            return this.patch(this.delegate.createSocket(s, v));
        }

        @Override  // javax.net.SocketFactory
        public Socket createSocket(String s, int v, InetAddress inetAddress0, int v1) throws IOException {
        }

        @Override  // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress0, int v) throws IOException {
        }

        @Override  // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress0, int v, InetAddress inetAddress1, int v1) throws IOException {
        }

        @Override  // javax.net.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket0, String s, int v, boolean z) throws IOException {
        }

        @Override  // javax.net.ssl.SSLSocketFactory
        public String[] getDefaultCipherSuites() {
        }

        @Override  // javax.net.ssl.SSLSocketFactory
        public String[] getSupportedCipherSuites() {
        }

        private Socket patch(Socket socket0) {
            if(((socket0 instanceof SSLSocket)) && Build.VERSION.SDK_INT <= 20 && Build.VERSION.SDK_INT >= 16) {
                ((SSLSocket)socket0).setEnabledProtocols(((SSLSocket)socket0).getSupportedProtocols());
            }
            return socket0;
        }
    }

    public static final class DJIX509TrustManager implements X509TrustManager {
        private X509TrustManager defaultTM;

        public DJIX509TrustManager(KeyStore keyStore0) throws NoSuchAlgorithmException, KeyStoreException {
        }

        @Override  // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
        }

        @Override  // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
        }

        private X509TrustManager findTrustManager(TrustManager[] arr_trustManager) {
        }

        @Override  // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
        }

        private void searchCertificateRevocationList(X509Certificate[] arr_x509Certificate) throws CertificateNotYetValidException {
        }

        private boolean searchRootCert(X509Certificate x509Certificate0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RevokedCert extends Enum {
        private static final RevokedCert[] $VALUES;
        public static final enum RevokedCert REVOKED_DJI;
        private String alias;
        private String certificate;

        static {
        }

        private RevokedCert(String s, int v, String s1, String s2) {
        }

        static String access$200(RevokedCert httpsHelper$RevokedCert0) {
            return httpsHelper$RevokedCert0.certificate;
        }

        public static RevokedCert valueOf(String s) {
        }

        public static RevokedCert[] values() {
            return (RevokedCert[])RevokedCert.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RootCA extends Enum {
        private static final RootCA[] $VALUES;
        public static final enum RootCA AMAZON_ROOT_CA1;
        public static final enum RootCA AMAZON_ROOT_CA2;
        public static final enum RootCA AMAZON_ROOT_CA3;
        public static final enum RootCA AMAZON_ROOT_CA4;
        public static final enum RootCA BALTIMORE_CYBER_TRUST_ROOT;
        public static final enum RootCA COMODO_RSA_CERTIFICATION_AUTHORITY;
        public static final enum RootCA DIGICERT_HIGH_ASSURANCE_EV_ROOT_CA;
        public static final enum RootCA EQUIFAX_SECURE_CERTIFICATE_AUTHORITY;
        public static final enum RootCA GLOBAL_SIGN_ROOT_CA;
        public static final enum RootCA GO_DADDY_ROOT_CERTIFICATE_AUTHORITY_G2;
        public static final enum RootCA GO_DADDY_SECURE_CERTIFICATE_AUTHORITY_G2;
        public static final enum RootCA SFSROOTCAG2;
        public static final enum RootCA STARFIELD_SERVICES_ROOT_CERTIFICATE_AUTHORITY;
        public static final enum RootCA STARFIELD_SERVICES_ROOT_CERTIFICATE_AUTHORITY_G2_INTERMEDIATE;
        private String alias;
        private String certificate;

        static {
        }

        private RootCA(String s, int v, String s1, String s2) {
        }

        static String access$000(RootCA httpsHelper$RootCA0) {
        }

        static String access$100(RootCA httpsHelper$RootCA0) {
        }

        public static RootCA valueOf(String s) {
        }

        public static RootCA[] values() {
        }
    }

    private static final String AMAZON_ROOT_CA1_ENCRYPTED;
    private static final String AMAZON_ROOT_CA2_ENCRYPTED;
    private static final String AMAZON_ROOT_CA3_ENCRYPTED;
    private static final String AMAZON_ROOT_CA4_ENCRYPTED;
    private static final String BALTIMORE_CYBER_TRUST_ROOT_ENCRYPTED;
    private static final List CERTIFICATES;
    private static final List CERTIFICATES_ENC_HASH;
    private static final List CERTIFICATES_HASH;
    private static final String COMODO_RSA_CERTIFICATION_AUTHORITY_ENCRYPTED;
    private static final String DIGICERT_HIGH_ASSURANCE_EV_ROOT_CA_ENCRYPTED;
    private static final String EQUIFAX_SECURE_CERTIFICATE_AUTHORITY_ENCRYPTED;
    private static final String GLOBAL_SIGN_ROOT_CA_ENCRYPTED;
    private static final String GO_DADDY_ROOT_CERTIFICATE_AUTHORITY_G2_ENCRYPTED;
    private static final String GO_DADDY_SECURE_CERTIFICATE_AUTHORITY_G2_ENCRYPTED;
    private static final List REVOKED_CERTIFICATES;
    private static final String SFSROOTCAG2_ENCRYPTED;
    private static final String STARFIELD_SERVICES_ROOT_CERTIFICATE_AUTHORITY_ENCRYPTED;
    private static final String STARFIELD_SERVICES_ROOT_CERTIFICATE_AUTHORITY_G2_INTERMEDIATE_ENCRYPTED;
    private static final String TAG;
    private static boolean sInit;
    private static KeyStore sKeyStore;
    private static List sRevokedCerts;
    private static List sRootCerts;

    static {
    }

    static List access$300() {
    }

    static String access$400() {
    }

    private static void checkCondition() {
    }

    public static SSLSocketFactory getDJISSLSocketFactoryForApache() {
        HttpsHelper.checkCondition();
        try {
            return new DJISSLSocketFactory(HttpsHelper.sKeyStore);
        }
        catch(KeyStoreException keyStoreException0) {
            keyStoreException0.printStackTrace();
            return null;
        }
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
            noSuchAlgorithmException0.printStackTrace();
            return null;
        }
        catch(UnrecoverableKeyException unrecoverableKeyException0) {
            unrecoverableKeyException0.printStackTrace();
            return null;
        }
        catch(KeyManagementException keyManagementException0) {
            keyManagementException0.printStackTrace();
            return null;
        }
    }

    public static javax.net.ssl.SSLSocketFactory getDJISSLSocketFactoryForJavax() {
        try {
            TrustManagerFactory trustManagerFactory0 = TrustManagerFactory.getInstance("PKIX");
            trustManagerFactory0.init(HttpsHelper.sKeyStore);
            TrustManager[] arr_trustManager = trustManagerFactory0.getTrustManagers();
            SSLContext sSLContext0 = SSLContext.getInstance("TLS");
            sSLContext0.init(null, arr_trustManager, new SecureRandom());
            return new DJISSLSocketFactoryJavaX(sSLContext0.getSocketFactory());
        }
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
            noSuchAlgorithmException0.printStackTrace();
            return null;
        }
        catch(KeyStoreException keyStoreException0) {
            keyStoreException0.printStackTrace();
            return null;
        }
        catch(KeyManagementException keyManagementException0) {
            keyManagementException0.printStackTrace();
            return null;
        }
    }

    public static List getRootCerts() {
        HttpsHelper.checkCondition();
        return HttpsHelper.sRootCerts;
    }

    public static DJIX509TrustManager getTrustManager() {
    }

    private static byte[] sha256(String s) {
    }
}

