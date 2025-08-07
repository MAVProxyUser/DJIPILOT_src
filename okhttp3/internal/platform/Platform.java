package okhttp3.internal.platform;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import okio.Buffer;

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
    }

    public TrustRootIndex buildTrustRootIndex(X509TrustManager x509TrustManager0) {
    }

    static byte[] concatLengthPrefixed(List list0) {
        Buffer buffer0 = new Buffer();
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Protocol protocol0 = (Protocol)list0.get(v1);
            if(protocol0 != Protocol.HTTP_1_0) {
                buffer0.writeByte(protocol0.toString().length());
                buffer0.writeUtf8(protocol0.toString());
            }
        }
        return buffer0.readByteArray();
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
    }

    public SSLContext getSSLContext() {
    }

    public String getSelectedProtocol(SSLSocket sSLSocket0) {
    }

    public Object getStackTraceForCloseable(String s) {
    }

    public boolean isCleartextTrafficPermitted(String s) {
    }

    public static boolean isConscryptPreferred() {
    }

    public void log(int v, String s, Throwable throwable0) {
    }

    public void logCloseableLeak(String s, Object object0) {
    }

    static Object readFieldOrNull(Object object0, Class class0, String s) {
    }

    @Override
    public String toString() {
    }

    protected X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
    }
}

