package okhttp3;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.Util;

public final class ConnectionSpec {
    public static final class Builder {
        String[] cipherSuites;
        boolean supportsTlsExtensions;
        boolean tls;
        String[] tlsVersions;

        public Builder(ConnectionSpec connectionSpec0) {
        }

        Builder(boolean z) {
        }

        public Builder allEnabledCipherSuites() {
            if(this.tls) {
                this.cipherSuites = null;
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public Builder allEnabledTlsVersions() {
        }

        public ConnectionSpec build() {
        }

        public Builder cipherSuites(String[] arr_s) {
        }

        public Builder cipherSuites(CipherSuite[] arr_cipherSuite) {
        }

        public Builder supportsTlsExtensions(boolean z) {
            if(this.tls) {
                this.supportsTlsExtensions = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public Builder tlsVersions(String[] arr_s) {
        }

        public Builder tlsVersions(TlsVersion[] arr_tlsVersion) {
        }
    }

    private static final CipherSuite[] APPROVED_CIPHER_SUITES;
    public static final ConnectionSpec CLEARTEXT;
    public static final ConnectionSpec COMPATIBLE_TLS;
    public static final ConnectionSpec MODERN_TLS;
    private static final CipherSuite[] RESTRICTED_CIPHER_SUITES;
    public static final ConnectionSpec RESTRICTED_TLS;
    final String[] cipherSuites;
    final boolean supportsTlsExtensions;
    final boolean tls;
    final String[] tlsVersions;

    static {
    }

    ConnectionSpec(Builder connectionSpec$Builder0) {
    }

    void apply(SSLSocket sSLSocket0, boolean z) {
    }

    public List cipherSuites() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return this.tls ? ((0x20F + Arrays.hashCode(this.cipherSuites)) * 0x1F + Arrays.hashCode(this.tlsVersions)) * 0x1F + (this.supportsTlsExtensions ^ 1) : 17;
    }

    public boolean isCompatible(SSLSocket sSLSocket0) {
    }

    public boolean isTls() {
    }

    private ConnectionSpec supportedSpec(SSLSocket sSLSocket0, boolean z) {
        String[] arr_s3;
        String[] arr_s1;
        if(this.cipherSuites == null) {
            arr_s1 = sSLSocket0.getEnabledCipherSuites();
        }
        else {
            String[] arr_s = sSLSocket0.getEnabledCipherSuites();
            arr_s1 = Util.intersect(CipherSuite.ORDER_BY_NAME, arr_s, this.cipherSuites);
        }
        if(this.tlsVersions == null) {
            arr_s3 = sSLSocket0.getEnabledProtocols();
        }
        else {
            String[] arr_s2 = sSLSocket0.getEnabledProtocols();
            arr_s3 = Util.intersect(Util.NATURAL_ORDER, arr_s2, this.tlsVersions);
        }
        String[] arr_s4 = sSLSocket0.getSupportedCipherSuites();
        int v = Util.indexOf(CipherSuite.ORDER_BY_NAME, arr_s4, "TLS_FALLBACK_SCSV");
        if((z) && v != -1) {
            arr_s1 = Util.concat(arr_s1, arr_s4[v]);
        }
        return new Builder(this).cipherSuites(arr_s1).tlsVersions(arr_s3).build();
    }

    public boolean supportsTlsExtensions() {
        return this.supportsTlsExtensions;
    }

    public List tlsVersions() {
    }

    @Override
    public String toString() {
    }
}

