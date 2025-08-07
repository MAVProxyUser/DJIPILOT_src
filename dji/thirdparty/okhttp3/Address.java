package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.Util;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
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

    @Nullable
    public CertificatePinner certificatePinner() {
        return this.certificatePinner;
    }

    public List connectionSpecs() {
    }

    public Dns dns() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    boolean equalsNonHost(Address address0) {
        return (this.dns.equals(address0.dns)) && (this.proxyAuthenticator.equals(address0.proxyAuthenticator)) && (this.protocols.equals(address0.protocols)) && (this.connectionSpecs.equals(address0.connectionSpecs)) && (this.proxySelector.equals(address0.proxySelector)) && (Util.equal(this.proxy, address0.proxy)) && (Util.equal(this.sslSocketFactory, address0.sslSocketFactory)) && (Util.equal(this.hostnameVerifier, address0.hostnameVerifier)) && (Util.equal(this.certificatePinner, address0.certificatePinner)) && this.url().port() == address0.url().port();
    }

    @Override
    public int hashCode() {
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

