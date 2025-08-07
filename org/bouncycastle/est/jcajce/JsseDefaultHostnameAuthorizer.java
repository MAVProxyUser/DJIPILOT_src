package org.bouncycastle.est.jcajce;

import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.Set;
import javax.net.ssl.SSLSession;

public class JsseDefaultHostnameAuthorizer implements JsseHostnameAuthorizer {
    private final Set knownSuffixes;

    public JsseDefaultHostnameAuthorizer(Set set0) {
    }

    public static boolean isValidNameMatch(String s, String s1, Set set0) throws IOException {
    }

    @Override  // org.bouncycastle.est.jcajce.JsseHostnameAuthorizer
    public boolean verified(String s, SSLSession sSLSession0) throws IOException {
    }

    public boolean verify(String s, X509Certificate x509Certificate0) throws IOException {
    }
}

