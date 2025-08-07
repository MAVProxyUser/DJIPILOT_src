package dji.thirdparty.okhttp3.internal.platform;

import android.net.http.X509TrustManagerExtensions;
import dji.thirdparty.okhttp3.internal.tls.CertificateChainCleaner;
import dji.thirdparty.okhttp3.internal.tls.TrustRootIndex;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

// Possible obfuscator helper class
class AndroidPlatform extends Platform {
    static final class AndroidCertificateChainCleaner extends CertificateChainCleaner {
        private final Method checkServerTrusted;
        private final Object x509TrustManagerExtensions;

        AndroidCertificateChainCleaner(Object object0, Method method0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.tls.CertificateChainCleaner
        public List clean(List list0, String s) throws SSLPeerUnverifiedException {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
            return 0;
        }
    }

    static final class AndroidTrustRootIndex implements TrustRootIndex {
        private final Method findByIssuerAndSignatureMethod;
        private final X509TrustManager trustManager;

        AndroidTrustRootIndex(X509TrustManager x509TrustManager0, Method method0) {
            this.findByIssuerAndSignatureMethod = method0;
            this.trustManager = x509TrustManager0;
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.tls.TrustRootIndex
        public X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate0) {
        }

        @Override
        public int hashCode() {
        }
    }

    static final class CloseGuard {
        private final Method getMethod;
        private final Method openMethod;
        private final Method warnIfOpenMethod;

        CloseGuard(Method method0, Method method1, Method method2) {
        }

        Object createAndOpen(String s) {
        }

        static CloseGuard get() {
        }

        boolean warnIfOpen(Object object0) {
        }
    }

    private static final int MAX_LOG_LENGTH;
    private final CloseGuard closeGuard;
    private final OptionalMethod getAlpnSelectedProtocol;
    private final OptionalMethod setAlpnProtocols;
    private final OptionalMethod setHostname;
    private final OptionalMethod setUseSessionTickets;
    private final Class sslParametersClass;

    AndroidPlatform(Class class0, OptionalMethod optionalMethod0, OptionalMethod optionalMethod1, OptionalMethod optionalMethod2, OptionalMethod optionalMethod3) {
    }

    private boolean api23IsCleartextTrafficPermitted(String s, Class class0, Object object0) throws InvocationTargetException, IllegalAccessException {
    }

    private boolean api24IsCleartextTrafficPermitted(String s, Class class0, Object object0) throws InvocationTargetException, IllegalAccessException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public CertificateChainCleaner buildCertificateChainCleaner(X509TrustManager x509TrustManager0) {
        try {
            return new AndroidCertificateChainCleaner(new X509TrustManagerExtensions(x509TrustManager0), X509TrustManagerExtensions.class.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        }
        catch(Exception unused_ex) {
            return super.buildCertificateChainCleaner(x509TrustManager0);
        }
    }

    public static Platform buildIfSupported() {
        Class class1;
        Class class0 = byte[].class;
        try {
            class1 = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            return new AndroidPlatform(class1, new OptionalMethod(null, "setUseSessionTickets", new Class[]{Boolean.TYPE}), new OptionalMethod(null, "setHostname", new Class[]{String.class}), new OptionalMethod(class0, "getAlpnSelectedProtocol", new Class[0]), new OptionalMethod(null, "setAlpnProtocols", new Class[]{class0}));
        }
        catch(ClassNotFoundException unused_ex) {
            try {
                class1 = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
                return new AndroidPlatform(class1, new OptionalMethod(null, "setUseSessionTickets", new Class[]{Boolean.TYPE}), new OptionalMethod(null, "setHostname", new Class[]{String.class}), new OptionalMethod(class0, "getAlpnSelectedProtocol", new Class[0]), new OptionalMethod(null, "setAlpnProtocols", new Class[]{class0}));
            }
            catch(ClassNotFoundException unused_ex) {
                return null;
            }
        }
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public TrustRootIndex buildTrustRootIndex(X509TrustManager x509TrustManager0) {
        try {
            Method method0 = x509TrustManager0.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            method0.setAccessible(true);
            return new AndroidTrustRootIndex(x509TrustManager0, method0);
        }
        catch(NoSuchMethodException unused_ex) {
            return super.buildTrustRootIndex(x509TrustManager0);
        }
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public void connectSocket(Socket socket0, InetSocketAddress inetSocketAddress0, int v) throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public SSLContext getSSLContext() {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public Object getStackTraceForCloseable(String s) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public boolean isCleartextTrafficPermitted(String s) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public void log(int v, String s, Throwable throwable0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public void logCloseableLeak(String s, Object object0) {
    }

    private static boolean supportsAlpn() {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    protected X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
    }
}

