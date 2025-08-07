package okhttp3.internal.tls;

import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

public final class BasicCertificateChainCleaner extends CertificateChainCleaner {
    private static final int MAX_SIGNERS;
    private final TrustRootIndex trustRootIndex;

    public BasicCertificateChainCleaner(TrustRootIndex trustRootIndex0) {
    }

    @Override  // okhttp3.internal.tls.CertificateChainCleaner
    public List clean(List list0, String s) throws SSLPeerUnverifiedException {
    }

    @Override
    public boolean equals(Object object0) {
        return object0 == this ? true : ((object0 instanceof BasicCertificateChainCleaner)) && (((BasicCertificateChainCleaner)object0).trustRootIndex.equals(this.trustRootIndex));
    }

    @Override
    public int hashCode() {
        return this.trustRootIndex.hashCode();
    }

    private boolean verifySignature(X509Certificate x509Certificate0, X509Certificate x509Certificate1) {
    }
}

