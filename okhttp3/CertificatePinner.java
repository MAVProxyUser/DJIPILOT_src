package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.ByteString;

public final class CertificatePinner {
    public static final class Builder {
        private final List pins;

        public Builder add(String s, String[] arr_s) {
            if(s != null) {
                for(int v = 0; v < arr_s.length; ++v) {
                    Pin certificatePinner$Pin0 = new Pin(s, arr_s[v]);
                    this.pins.add(certificatePinner$Pin0);
                }
                return this;
            }
            throw new NullPointerException("pattern == null");
        }

        public CertificatePinner build() {
        }
    }

    static final class Pin {
        private static final String WILDCARD;
        final String canonicalHostname;
        final ByteString hash;
        final String hashAlgorithm;
        final String pattern;

        Pin(String s, String s1) {
        }

        @Override
        public boolean equals(Object object0) {
            return ((object0 instanceof Pin)) && (this.pattern.equals(((Pin)object0).pattern)) && (this.hashAlgorithm.equals(((Pin)object0).hashAlgorithm)) && (this.hash.equals(((Pin)object0).hash));
        }

        @Override
        public int hashCode() {
        }

        boolean matches(String s) {
        }

        @Override
        public String toString() {
        }
    }

    public static final CertificatePinner DEFAULT;
    private final CertificateChainCleaner certificateChainCleaner;
    private final Set pins;

    static {
        CertificatePinner.DEFAULT = new Builder().build();
    }

    CertificatePinner(Set set0, CertificateChainCleaner certificateChainCleaner0) {
    }

    public void check(String s, List list0) throws SSLPeerUnverifiedException {
    }

    public void check(String s, Certificate[] arr_certificate) throws SSLPeerUnverifiedException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    List findMatchingPins(String s) {
    }

    @Override
    public int hashCode() {
    }

    public static String pin(Certificate certificate0) {
    }

    static ByteString sha1(X509Certificate x509Certificate0) {
    }

    static ByteString sha256(X509Certificate x509Certificate0) {
    }

    CertificatePinner withCertificateChainCleaner(CertificateChainCleaner certificateChainCleaner0) {
    }
}

