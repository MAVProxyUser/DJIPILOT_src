package dji.thirdparty.okhttp3.internal.platform;

import java.security.Provider;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.Conscrypt;

// Possible obfuscator helper class
public class ConscryptPlatform extends Platform {
    public static Platform buildIfSupported() {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public void configureSslSocketFactory(SSLSocketFactory sSLSocketFactory0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
    }

    private Provider getProvider() {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public SSLContext getSSLContext() {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    @Nullable
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        return Conscrypt.isConscrypt(sSLSocket0) ? Conscrypt.getApplicationProtocol(sSLSocket0) : super.getSelectedProtocol(sSLSocket0);
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
    }
}

