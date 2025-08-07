package dji.thirdparty.okhttp3;

import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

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
        }

        public Builder allEnabledTlsVersions() {
        }

        public ConnectionSpec build() {
        }

        public Builder cipherSuites(CipherSuite[] arr_cipherSuite) {
        }

        public Builder cipherSuites(String[] arr_s) {
        }

        public Builder supportsTlsExtensions(boolean z) {
        }

        public Builder tlsVersions(TlsVersion[] arr_tlsVersion) {
        }

        public Builder tlsVersions(String[] arr_s) {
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

    @Nullable
    public List cipherSuites() {
        return this.cipherSuites == null ? null : CipherSuite.forJavaNames(this.cipherSuites);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public boolean isCompatible(SSLSocket sSLSocket0) {
    }

    public boolean isTls() {
    }

    private ConnectionSpec supportedSpec(SSLSocket sSLSocket0, boolean z) {
    }

    public boolean supportsTlsExtensions() {
    }

    @Nullable
    public List tlsVersions() {
        return this.tlsVersions == null ? null : TlsVersion.forJavaNames(this.tlsVersions);
    }

    @Override
    public String toString() {
    }
}

