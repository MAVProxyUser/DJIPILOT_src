package dji.thirdparty.okhttp3;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSession;

public final class Handshake {
    private final CipherSuite cipherSuite;
    private final List localCertificates;
    private final List peerCertificates;
    private final TlsVersion tlsVersion;

    private Handshake(TlsVersion tlsVersion0, CipherSuite cipherSuite0, List list0, List list1) {
    }

    public CipherSuite cipherSuite() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static Handshake get(TlsVersion tlsVersion0, CipherSuite cipherSuite0, List list0, List list1) {
    }

    public static Handshake get(SSLSession sSLSession0) throws IOException {
    }

    @Override
    public int hashCode() {
        return (((0x20F + this.tlsVersion.hashCode()) * 0x1F + this.cipherSuite.hashCode()) * 0x1F + this.peerCertificates.hashCode()) * 0x1F + this.localCertificates.hashCode();
    }

    public List localCertificates() {
    }

    public Principal localPrincipal() {
    }

    public List peerCertificates() {
    }

    @Nullable
    public Principal peerPrincipal() {
        return !this.peerCertificates.isEmpty() ? ((X509Certificate)this.peerCertificates.get(0)).getSubjectX500Principal() : null;
    }

    public TlsVersion tlsVersion() {
    }
}

