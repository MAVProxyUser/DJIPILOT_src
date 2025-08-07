package dji.thirdparty.okhttp3.internal.platform;

import dji.thirdparty.okhttp3.internal.tls.BasicCertificateChainCleaner;
import dji.thirdparty.okhttp3.internal.tls.CertificateChainCleaner;
import dji.thirdparty.okhttp3.internal.tls.TrustRootIndex;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class Platform {
    public static final int INFO;
    private static final Platform PLATFORM;
    public static final int WARN;
    private static final Logger logger;

    static {
    }

    public void afterHandshake(SSLSocket sSLSocket0) {
    }

    public static List alpnProtocolNames(List list0) {
    }

    public CertificateChainCleaner buildCertificateChainCleaner(SSLSocketFactory sSLSocketFactory0) {
    }

    public CertificateChainCleaner buildCertificateChainCleaner(X509TrustManager x509TrustManager0) {
        return new BasicCertificateChainCleaner(this.buildTrustRootIndex(x509TrustManager0));
    }

    public TrustRootIndex buildTrustRootIndex(X509TrustManager x509TrustManager0) {
    }

    static byte[] concatLengthPrefixed(List list0) {
    }

    public void configureSslSocketFactory(SSLSocketFactory sSLSocketFactory0) {
    }

    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
    }

    public void connectSocket(Socket socket0, InetSocketAddress inetSocketAddress0, int v) throws IOException {
    }

    private static Platform findPlatform() {
    }

    public static Platform get() {
    }

    public String getPrefix() {
        return "OkHttp";
    }

    public SSLContext getSSLContext() {
    }

    public String getSelectedProtocol(SSLSocket sSLSocket0) {
    }

    public Object getStackTraceForCloseable(String s) {
    }

    public boolean isCleartextTrafficPermitted(String s) {
        return true;
    }

    public static boolean isConscryptPreferred() {
    }

    public void log(int v, String s, Throwable throwable0) {
    }

    public void logCloseableLeak(String s, Object object0) {
    }

    static Object readFieldOrNull(Object object0, Class class0, String s) {
    }

    protected X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
        try {
            Object object0 = Platform.readFieldOrNull(sSLSocketFactory0, Class.forName("sun.security.ssl.SSLContextImpl"), "context");
            return object0 == null ? null : ((X509TrustManager)Platform.readFieldOrNull(object0, X509TrustManager.class, "trustManager"));
        }
        catch(ClassNotFoundException unused_ex) {
            return null;
        }
    }
}

