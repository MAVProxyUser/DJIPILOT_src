package okhttp3.internal.tls;

import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.platform.Platform;

public abstract class CertificateChainCleaner {
    public abstract List clean(List arg1, String arg2) throws SSLPeerUnverifiedException;

    public static CertificateChainCleaner get(X509TrustManager x509TrustManager0) {
        return Platform.get().buildCertificateChainCleaner(x509TrustManager0);
    }

    public static CertificateChainCleaner get(X509Certificate[] arr_x509Certificate) {
    }
}

