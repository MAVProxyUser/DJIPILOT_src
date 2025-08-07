package okhttp3;

import java.io.IOException;
import java.security.Principal;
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
        return this.cipherSuite;
    }

    @Override
    public boolean equals(@Nullable Object object0) {
        return !(object0 instanceof Handshake) ? false : (this.tlsVersion.equals(((Handshake)object0).tlsVersion)) && (this.cipherSuite.equals(((Handshake)object0).cipherSuite)) && (this.peerCertificates.equals(((Handshake)object0).peerCertificates)) && (this.localCertificates.equals(((Handshake)object0).localCertificates));
    }

    public static Handshake get(SSLSession sSLSession0) throws IOException {
    }

    public static Handshake get(TlsVersion tlsVersion0, CipherSuite cipherSuite0, List list0, List list1) {
    }

    @Override
    public int hashCode() {
    }

    public List localCertificates() {
        return this.localCertificates;
    }

    public Principal localPrincipal() {
    }

    public List peerCertificates() {
    }

    public Principal peerPrincipal() {
    }

    public TlsVersion tlsVersion() {
        return this.tlsVersion;
    }
}

