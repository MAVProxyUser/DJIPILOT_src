package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

public final class Address {
    final CertificatePinner certificatePinner;
    final List connectionSpecs;
    final Dns dns;
    final HostnameVerifier hostnameVerifier;
    final List protocols;
    final Proxy proxy;
    final Authenticator proxyAuthenticator;
    final ProxySelector proxySelector;
    final SocketFactory socketFactory;
    final SSLSocketFactory sslSocketFactory;
    final HttpUrl url;

    public Address(String s, int v, Dns dns0, SocketFactory socketFactory0, SSLSocketFactory sSLSocketFactory0, HostnameVerifier hostnameVerifier0, CertificatePinner certificatePinner0, Authenticator authenticator0, Proxy proxy0, List list0, List list1, ProxySelector proxySelector0) {
    }

    public CertificatePinner certificatePinner() {
    }

    public List connectionSpecs() {
    }

    public Dns dns() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    boolean equalsNonHost(Address address0) {
    }

    @Override
    public int hashCode() {
        int v = ((((((0x20F + this.url.hashCode()) * 0x1F + this.dns.hashCode()) * 0x1F + this.proxyAuthenticator.hashCode()) * 0x1F + this.protocols.hashCode()) * 0x1F + this.connectionSpecs.hashCode()) * 0x1F + this.proxySelector.hashCode()) * 0x1F;
        int v1 = 0;
        int v2 = this.proxy == null ? 0 : this.proxy.hashCode();
        int v3 = this.sslSocketFactory == null ? 0 : this.sslSocketFactory.hashCode();
        int v4 = this.hostnameVerifier == null ? 0 : this.hostnameVerifier.hashCode();
        CertificatePinner certificatePinner0 = this.certificatePinner;
        if(certificatePinner0 != null) {
            v1 = certificatePinner0.hashCode();
        }
        return (((v + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1;
    }

    public HostnameVerifier hostnameVerifier() {
    }

    public List protocols() {
    }

    public Proxy proxy() {
    }

    public Authenticator proxyAuthenticator() {
    }

    public ProxySelector proxySelector() {
        return this.proxySelector;
    }

    public SocketFactory socketFactory() {
    }

    public SSLSocketFactory sslSocketFactory() {
    }

    @Override
    public String toString() {
    }

    public HttpUrl url() {
    }
}

