package org.bouncycastle.est.jcajce;

import java.net.Socket;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.KeyManager;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.est.ESTClientProvider;
import org.bouncycastle.est.ESTService;
import org.bouncycastle.est.ESTServiceBuilder;

public class JsseESTServiceBuilder extends ESTServiceBuilder {
    protected Long absoluteLimit;
    protected ChannelBindingProvider bindingProvider;
    protected boolean filterCipherSuites;
    protected JsseHostnameAuthorizer hostNameAuthorizer;
    protected SSLSocketFactoryCreator socketFactoryCreator;
    protected SSLSocketFactoryCreatorBuilder sslSocketFactoryCreatorBuilder;
    protected Set supportedSuites;
    protected int timeoutMillis;

    public JsseESTServiceBuilder(String s) {
        super(s);
        this.hostNameAuthorizer = new JsseDefaultHostnameAuthorizer(null);
        this.timeoutMillis = 0;
        this.supportedSuites = new HashSet();
        this.filterCipherSuites = true;
        this.sslSocketFactoryCreatorBuilder = new SSLSocketFactoryCreatorBuilder(JcaJceUtils.getTrustAllTrustManager());
    }

    public JsseESTServiceBuilder(String s, X509TrustManager x509TrustManager0) {
    }

    public JsseESTServiceBuilder(String s, SSLSocketFactoryCreator sSLSocketFactoryCreator0) {
    }

    public JsseESTServiceBuilder(String s, X509TrustManager[] arr_x509TrustManager) {
    }

    public JsseESTServiceBuilder addCipherSuites(String s) {
    }

    public JsseESTServiceBuilder addCipherSuites(String[] arr_s) {
    }

    @Override  // org.bouncycastle.est.ESTServiceBuilder
    public ESTService build() {

        class org.bouncycastle.est.jcajce.JsseESTServiceBuilder.1 implements ChannelBindingProvider {
            org.bouncycastle.est.jcajce.JsseESTServiceBuilder.1() {
                JsseESTServiceBuilder.this = jsseESTServiceBuilder0;
                super();
            }

            @Override  // org.bouncycastle.est.jcajce.ChannelBindingProvider
            public boolean canAccessChannelBinding(Socket socket0) {
            }

            @Override  // org.bouncycastle.est.jcajce.ChannelBindingProvider
            public byte[] getChannelBinding(Socket socket0, String s) {
            }
        }

    }

    public JsseESTServiceBuilder withChannelBindingProvider(ChannelBindingProvider channelBindingProvider0) {
    }

    @Override  // org.bouncycastle.est.ESTServiceBuilder
    public ESTServiceBuilder withClientProvider(ESTClientProvider eSTClientProvider0) {
    }

    public JsseESTServiceBuilder withClientProvider(ESTClientProvider eSTClientProvider0) {
    }

    public JsseESTServiceBuilder withFilterCipherSuites(boolean z) {
    }

    public JsseESTServiceBuilder withHostNameAuthorizer(JsseHostnameAuthorizer jsseHostnameAuthorizer0) {
    }

    public JsseESTServiceBuilder withKeyManager(KeyManager keyManager0) {
    }

    public JsseESTServiceBuilder withKeyManagers(KeyManager[] arr_keyManager) {
    }

    public JsseESTServiceBuilder withProvider(String s) throws NoSuchProviderException {
    }

    public JsseESTServiceBuilder withProvider(Provider provider0) {
    }

    public JsseESTServiceBuilder withReadLimit(long v) {
    }

    public JsseESTServiceBuilder withSecureRandom(SecureRandom secureRandom0) {
    }

    public JsseESTServiceBuilder withTLSVersion(String s) {
    }

    public JsseESTServiceBuilder withTimeout(int v) {
    }
}

