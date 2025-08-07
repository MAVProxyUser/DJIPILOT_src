package org.bouncycastle.est.jcajce;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

class SSLSocketFactoryCreatorBuilder {
    protected KeyManager[] keyManagers;
    protected SecureRandom secureRandom;
    protected Provider tlsProvider;
    protected String tlsVersion;
    protected X509TrustManager[] trustManagers;

    public SSLSocketFactoryCreatorBuilder(X509TrustManager x509TrustManager0) {
    }

    public SSLSocketFactoryCreatorBuilder(X509TrustManager[] arr_x509TrustManager) {
    }

    public SSLSocketFactoryCreator build() {
        return new SSLSocketFactoryCreator() {
            {
                SSLSocketFactoryCreatorBuilder.this = sSLSocketFactoryCreatorBuilder0;
                super();
            }

            @Override  // org.bouncycastle.est.jcajce.SSLSocketFactoryCreator
            public SSLSocketFactory createFactory() throws NoSuchAlgorithmException, NoSuchProviderException, KeyManagementException {
            }

            @Override  // org.bouncycastle.est.jcajce.SSLSocketFactoryCreator
            public boolean isTrusted() {
            }
        };
    }

    public SSLSocketFactoryCreatorBuilder withKeyManager(KeyManager keyManager0) {
    }

    public SSLSocketFactoryCreatorBuilder withKeyManagers(KeyManager[] arr_keyManager) {
        this.keyManagers = arr_keyManager;
        return this;
    }

    public SSLSocketFactoryCreatorBuilder withProvider(String s) throws NoSuchProviderException {
    }

    public SSLSocketFactoryCreatorBuilder withProvider(Provider provider0) {
    }

    public SSLSocketFactoryCreatorBuilder withSecureRandom(SecureRandom secureRandom0) {
    }

    public SSLSocketFactoryCreatorBuilder withTLSVersion(String s) {
    }
}

