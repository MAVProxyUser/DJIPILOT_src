package org.bouncycastle.est.jcajce;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Set;
import javax.net.ssl.SSLSocketFactory;
import org.bouncycastle.est.ESTClientSourceProvider;
import org.bouncycastle.est.Source;

class DefaultESTClientSourceProvider implements ESTClientSourceProvider {
    private final Long absoluteLimit;
    private final ChannelBindingProvider bindingProvider;
    private final Set cipherSuites;
    private final boolean filterSupportedSuites;
    private final JsseHostnameAuthorizer hostNameAuthorizer;
    private final SSLSocketFactory sslSocketFactory;
    private final int timeout;

    public DefaultESTClientSourceProvider(SSLSocketFactory sSLSocketFactory0, JsseHostnameAuthorizer jsseHostnameAuthorizer0, int v, ChannelBindingProvider channelBindingProvider0, Set set0, Long long0, boolean z) throws GeneralSecurityException {
    }

    @Override  // org.bouncycastle.est.ESTClientSourceProvider
    public Source makeSource(String s, int v) throws IOException {
    }
}

