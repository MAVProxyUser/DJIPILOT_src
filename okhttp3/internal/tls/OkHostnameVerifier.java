package okhttp3.internal.tls;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

public final class OkHostnameVerifier implements HostnameVerifier {
    private static final int ALT_DNS_NAME;
    private static final int ALT_IPA_NAME;
    public static final OkHostnameVerifier INSTANCE;

    static {
        OkHostnameVerifier.INSTANCE = new OkHostnameVerifier();
    }

    public static List allSubjectAltNames(X509Certificate x509Certificate0) {
        List list0 = OkHostnameVerifier.getSubjectAltNames(x509Certificate0, 7);
        List list1 = OkHostnameVerifier.getSubjectAltNames(x509Certificate0, 2);
        List list2 = new ArrayList(list0.size() + list1.size());
        list2.addAll(list0);
        list2.addAll(list1);
        return list2;
    }

    private static List getSubjectAltNames(X509Certificate x509Certificate0, int v) {
    }

    public boolean verify(String s, X509Certificate x509Certificate0) {
    }

    @Override  // javax.net.ssl.HostnameVerifier
    public boolean verify(String s, SSLSession sSLSession0) {
        try {
            return this.verify(s, ((X509Certificate)sSLSession0.getPeerCertificates()[0]));
        }
        catch(SSLException unused_ex) {
            return false;
        }
    }

    private boolean verifyHostname(String s, X509Certificate x509Certificate0) {
    }

    public boolean verifyHostname(String s, String s1) {
    }

    private boolean verifyIpAddress(String s, X509Certificate x509Certificate0) {
    }
}

