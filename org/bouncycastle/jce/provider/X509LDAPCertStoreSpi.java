package org.bouncycastle.jce.provider;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStoreException;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertStoreSpi;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.x509.CertificatePair;
import org.bouncycastle.jce.X509LDAPCertStoreParameters;

public class X509LDAPCertStoreSpi extends CertStoreSpi {
    private static String LDAP_PROVIDER;
    private static String REFERRALS_IGNORE;
    private static final String SEARCH_SECURITY_LEVEL;
    private static final String URL_CONTEXT_PREFIX;
    private X509LDAPCertStoreParameters params;

    static {
    }

    public X509LDAPCertStoreSpi(CertStoreParameters certStoreParameters0) throws InvalidAlgorithmParameterException {
    }

    private Set certSubjectSerialSearch(X509CertSelector x509CertSelector0, String[] arr_s, String s, String s1) throws CertStoreException {
        String s4;
        Set set1;
        Set set0 = new HashSet();
        try {
            byte[] arr_b = x509CertSelector0.getSubjectAsBytes();
            if(arr_b == null && (x509CertSelector0.getSubjectAsString() == null && x509CertSelector0.getCertificate() == null)) {
                set1 = this.search(s, "*", arr_s);
            }
            else {
                String s2 = null;
                X509Certificate x509Certificate0 = x509CertSelector0.getCertificate();
                if(x509Certificate0 == null) {
                    s4 = x509CertSelector0.getSubjectAsBytes() == null ? x509CertSelector0.getSubjectAsString() : new X500Principal(x509CertSelector0.getSubjectAsBytes()).getName("RFC1779");
                }
                else {
                    String s3 = x509CertSelector0.getCertificate().getSubjectX500Principal().getName("RFC1779");
                    s2 = x509CertSelector0.getCertificate().getSerialNumber().toString();
                    s4 = s3;
                }
                set0.addAll(this.search(s, "*" + this.parseDN(s4, s1) + "*", arr_s));
                if(s2 == null || this.params.getSearchForSerialNumberIn() == null) {
                    return set0;
                }
                set1 = this.search(this.params.getSearchForSerialNumberIn(), "*" + s2 + "*", arr_s);
            }
            set0.addAll(set1);
            return set0;
        }
        catch(IOException iOException0) {
            throw new CertStoreException("exception processing selector: " + iOException0);
        }
        return set0;
    }

    private DirContext connectLDAP() throws NamingException {
    }

    @Override
    public Collection engineGetCRLs(CRLSelector cRLSelector0) throws CertStoreException {
    }

    @Override
    public Collection engineGetCertificates(CertSelector certSelector0) throws CertStoreException {
        ByteArrayInputStream byteArrayInputStream0;
        CertificateFactory certificateFactory0;
        if((certSelector0 instanceof X509CertSelector)) {
            X509CertSelector x509CertSelector0 = (X509CertSelector)certSelector0;
            Collection collection0 = new HashSet();
            Set set0 = this.getEndCertificates(x509CertSelector0);
            set0.addAll(this.getCACertificates(x509CertSelector0));
            set0.addAll(this.getCrossCertificates(x509CertSelector0));
            Iterator iterator0 = set0.iterator();
            try {
                certificateFactory0 = CertificateFactory.getInstance("X.509", "BC");
            alab1:
                while(true) {
                label_8:
                    if(!iterator0.hasNext()) {
                        return collection0;
                    }
                    Object object0 = iterator0.next();
                    byte[] arr_b = (byte[])object0;
                    if(arr_b == null || arr_b.length == 0) {
                        goto label_8;
                    }
                    ArrayList arrayList0 = new ArrayList();
                    arrayList0.add(arr_b);
                    try {
                        CertificatePair certificatePair0 = CertificatePair.getInstance(new ASN1InputStream(arr_b).readObject());
                        arrayList0.clear();
                        if(certificatePair0.getForward() != null) {
                            arrayList0.add(certificatePair0.getForward().getEncoded());
                        }
                        if(certificatePair0.getReverse() != null) {
                            arrayList0.add(certificatePair0.getReverse().getEncoded());
                        }
                    }
                    catch(IOException | IllegalArgumentException unused_ex) {
                    }
                    Iterator iterator1 = arrayList0.iterator();
                label_21:
                    while(iterator1.hasNext()) {
                        Object object1 = iterator1.next();
                        byteArrayInputStream0 = new ByteArrayInputStream(((byte[])object1));
                        break alab1;
                    }
                }
            }
            catch(Exception exception0) {
                throw new CertStoreException("certificate cannot be constructed from LDAP result: " + exception0);
            }
            try {
                Certificate certificate0 = certificateFactory0.generateCertificate(byteArrayInputStream0);
                if(!x509CertSelector0.match(certificate0)) {
                    goto label_21;
                }
                ((Set)collection0).add(certificate0);
            }
            catch(Exception unused_ex) {
            }
            goto label_21;
        }
        throw new CertStoreException("selector is not a X509CertSelector");
    }

    private Set getCACertificates(X509CertSelector x509CertSelector0) throws CertStoreException {
        String[] arr_s = {this.params.getCACertificateAttribute()};
        Set set0 = this.certSubjectSerialSearch(x509CertSelector0, arr_s, this.params.getLdapCACertificateAttributeName(), this.params.getCACertificateSubjectAttributeName());
        if(set0.isEmpty()) {
            set0.addAll(this.search(null, "*", arr_s));
        }
        return set0;
    }

    private Set getCrossCertificates(X509CertSelector x509CertSelector0) throws CertStoreException {
    }

    private Set getEndCertificates(X509CertSelector x509CertSelector0) throws CertStoreException {
    }

    private String parseDN(String s, String s1) {
    }

    private Set search(String s, String s1, String[] arr_s) throws CertStoreException {
    }
}

