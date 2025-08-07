package okhttp3.internal.tls;

import java.security.cert.X509Certificate;
import java.util.Map;

public final class BasicTrustRootIndex implements TrustRootIndex {
    private final Map subjectToCaCerts;

    public BasicTrustRootIndex(X509Certificate[] arr_x509Certificate) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // okhttp3.internal.tls.TrustRootIndex
    public X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate0) {
    }

    @Override
    public int hashCode() {
    }
}

