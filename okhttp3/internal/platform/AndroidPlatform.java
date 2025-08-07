package okhttp3.internal.platform;

import android.net.http.X509TrustManagerExtensions;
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
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;

// Possible obfuscator helper class
class AndroidPlatform extends Platform {
    static final class AndroidCertificateChainCleaner extends CertificateChainCleaner {
        private final Method checkServerTrusted;
        private final Object x509TrustManagerExtensions;

        AndroidCertificateChainCleaner(Object object0, Method method0) {
        }

        @Override  // okhttp3.internal.tls.CertificateChainCleaner
        public List clean(List list0, String s) throws SSLPeerUnverifiedException {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    static final class AndroidTrustRootIndex implements TrustRootIndex {
        private final Method findByIssuerAndSignatureMethod;
        private final X509TrustManager trustManager;

        AndroidTrustRootIndex(X509TrustManager x509TrustManager0, Method method0) {
        }

        @Override
        public boolean equals(Object object0) {
            if(object0 == this) {
                return true;
            }
            return !(object0 instanceof AndroidTrustRootIndex) ? false : (this.trustManager.equals(((AndroidTrustRootIndex)object0).trustManager)) && (this.findByIssuerAndSignatureMethod.equals(((AndroidTrustRootIndex)object0).findByIssuerAndSignatureMethod));
        }

        @Override  // okhttp3.internal.tls.TrustRootIndex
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
            try {
                Class class0 = Class.forName("dalvik.system.CloseGuard");
                return new CloseGuard(class0.getMethod("get"), class0.getMethod("open", String.class), class0.getMethod("warnIfOpen"));
            }
            catch(Exception unused_ex) {
                return new CloseGuard(null, null, null);
            }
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
        try {
            return ((Boolean)class0.getMethod("isCleartextTrafficPermitted").invoke(object0)).booleanValue();
        }
        catch(NoSuchMethodException unused_ex) {
            return super.isCleartextTrafficPermitted(s);
        }
    }

    private boolean api24IsCleartextTrafficPermitted(String s, Class class0, Object object0) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean)class0.getMethod("isCleartextTrafficPermitted", String.class).invoke(object0, s)).booleanValue();
        }
        catch(NoSuchMethodException unused_ex) {
            return this.api23IsCleartextTrafficPermitted(s, class0, object0);
        }
    }

    @Override  // okhttp3.internal.platform.Platform
    public CertificateChainCleaner buildCertificateChainCleaner(X509TrustManager x509TrustManager0) {
        try {
            return new AndroidCertificateChainCleaner(new X509TrustManagerExtensions(x509TrustManager0), X509TrustManagerExtensions.class.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        }
        catch(Exception unused_ex) {
            return super.buildCertificateChainCleaner(x509TrustManager0);
        }
    }

    public static Platform buildIfSupported() {
    }

    @Override  // okhttp3.internal.platform.Platform
    public TrustRootIndex buildTrustRootIndex(X509TrustManager x509TrustManager0) {
    }

    @Override  // okhttp3.internal.platform.Platform
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        if(s != null) {
            this.setUseSessionTickets.invokeOptionalWithoutCheckedException(sSLSocket0, new Object[]{Boolean.valueOf(true)});
            this.setHostname.invokeOptionalWithoutCheckedException(sSLSocket0, new Object[]{s});
        }
        if(this.setAlpnProtocols != null && (this.setAlpnProtocols.isSupported(sSLSocket0))) {
            Object[] arr_object = {AndroidPlatform.concatLengthPrefixed(list0)};
            this.setAlpnProtocols.invokeWithoutCheckedException(sSLSocket0, arr_object);
        }
    }

    @Override  // okhttp3.internal.platform.Platform
    public void connectSocket(Socket socket0, InetSocketAddress inetSocketAddress0, int v) throws IOException {
    }

    @Override  // okhttp3.internal.platform.Platform
    public SSLContext getSSLContext() {
    }

    @Override  // okhttp3.internal.platform.Platform
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
    }

    @Override  // okhttp3.internal.platform.Platform
    public Object getStackTraceForCloseable(String s) {
    }

    @Override  // okhttp3.internal.platform.Platform
    public boolean isCleartextTrafficPermitted(String s) {
    }

    @Override  // okhttp3.internal.platform.Platform
    public void log(int v, String s, Throwable throwable0) {
    }

    @Override  // okhttp3.internal.platform.Platform
    public void logCloseableLeak(String s, Object object0) {
        if(!this.closeGuard.warnIfOpen(object0)) {
            this.log(5, s, null);
        }
    }

    private static boolean supportsAlpn() {
    }

    @Override  // okhttp3.internal.platform.Platform
    protected X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
    }
}

