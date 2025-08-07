package dji.thirdparty.okhttp3.internal.tls;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

public final class OkHostnameVerifier implements HostnameVerifier {
    private static final int ALT_DNS_NAME;
    private static final int ALT_IPA_NAME;
    public static final OkHostnameVerifier INSTANCE;

    static {
    }

    public static List allSubjectAltNames(X509Certificate x509Certificate0) {
    }

    private static List getSubjectAltNames(X509Certificate x509Certificate0, int v) {
        List list0 = new ArrayList();
        try {
            Collection collection0 = x509Certificate0.getSubjectAlternativeNames();
            if(collection0 == null) {
                return Collections.emptyList();
            }
            for(Object object0: collection0) {
                List list1 = (List)object0;
                if(list1 == null || list1.size() < 2) {
                    continue;
                }
                Integer integer0 = (Integer)list1.get(0);
                if(integer0 == null || ((int)integer0) != v) {
                    continue;
                }
                String s = (String)list1.get(1);
                if(s == null) {
                    continue;
                }
                list0.add(s);
            }
        }
        catch(CertificateParsingException unused_ex) {
            return Collections.emptyList();
        }
        return list0;
    }

    public boolean verify(String s, X509Certificate x509Certificate0) {
    }

    @Override  // javax.net.ssl.HostnameVerifier
    public boolean verify(String s, SSLSession sSLSession0) {
    }

    private boolean verifyHostname(String s, X509Certificate x509Certificate0) {
    }

    public boolean verifyHostname(String s, String s1) {
        if(s != null && s.length() != 0 && !s.startsWith(".") && !s.endsWith("..") && s1 != null && s1.length() != 0 && !s1.startsWith(".") && !s1.endsWith("..")) {
            if(!s.endsWith(".")) {
                s = s + '.';
            }
            if(!s1.endsWith(".")) {
                s1 = s1 + '.';
            }
            String s2 = s1.toLowerCase(Locale.US);
            if(!s2.contains("*")) {
                return s.equals(s2);
            }
            if((s2.startsWith("*.")) && s2.indexOf(42, 1) == -1) {
                if(s.length() < s2.length()) {
                    return false;
                }
                if("*.".equals(s2)) {
                    return false;
                }
                String s3 = s2.substring(1);
                if(!s.endsWith(s3)) {
                    return false;
                }
                int v = s.length() - s3.length();
                return v <= 0 || s.lastIndexOf(46, v - 1) == -1;
            }
        }
        return false;
    }

    private boolean verifyIpAddress(String s, X509Certificate x509Certificate0) {
    }
}

