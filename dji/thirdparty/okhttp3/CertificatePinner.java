package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.tls.CertificateChainCleaner;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.ByteString;

public final class CertificatePinner {
    public static final class Builder {
        private final List pins;

        public Builder add(String s, String[] arr_s) {
        }

        public CertificatePinner build() {
            return new CertificatePinner(new LinkedHashSet(this.pins), null);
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
        }

        @Override
        public int hashCode() {
            return ((0x20F + this.pattern.hashCode()) * 0x1F + this.hashAlgorithm.hashCode()) * 0x1F + this.hash.hashCode();
        }

        boolean matches(String s) {
            if(this.pattern.startsWith("*.")) {
                int v = s.indexOf(46);
                return s.length() - v - 1 == this.canonicalHostname.length() && (s.regionMatches(false, v + 1, this.canonicalHostname, 0, this.canonicalHostname.length()));
            }
            return s.equals(this.canonicalHostname);
        }

        @Override
        public String toString() {
        }
    }

    public static final CertificatePinner DEFAULT;
    private final CertificateChainCleaner certificateChainCleaner;
    private final Set pins;

    static {
    }

    CertificatePinner(Set set0, @Nullable CertificateChainCleaner certificateChainCleaner0) {
        this.pins = set0;
        this.certificateChainCleaner = certificateChainCleaner0;
    }

    public void check(String s, List list0) throws SSLPeerUnverifiedException {
    }

    public void check(String s, Certificate[] arr_certificate) throws SSLPeerUnverifiedException {
        this.check(s, Arrays.asList(arr_certificate));
    }

    @Override
    public boolean equals(Object object0) {
    }

    List findMatchingPins(String s) {
        List list0 = Collections.emptyList();
        for(Object object0: this.pins) {
            Pin certificatePinner$Pin0 = (Pin)object0;
            if(!certificatePinner$Pin0.matches(s)) {
                continue;
            }
            if(list0.isEmpty()) {
                list0 = new ArrayList();
            }
            list0.add(certificatePinner$Pin0);
        }
        return list0;
    }

    @Override
    public int hashCode() {
    }

    public static String pin(Certificate certificate0) {
    }

    static ByteString sha1(X509Certificate x509Certificate0) {
        return ByteString.of(x509Certificate0.getPublicKey().getEncoded()).sha1();
    }

    static ByteString sha256(X509Certificate x509Certificate0) {
    }

    CertificatePinner withCertificateChainCleaner(CertificateChainCleaner certificateChainCleaner0) {
    }
}

