package org.bouncycastle.x509.util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.CertificatePair;
import org.bouncycastle.jce.X509LDAPCertStoreParameters;
import org.bouncycastle.jce.provider.X509CertPairParser;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.x509.X509AttributeCertStoreSelector;
import org.bouncycastle.x509.X509CRLStoreSelector;
import org.bouncycastle.x509.X509CertPairStoreSelector;
import org.bouncycastle.x509.X509CertStoreSelector;
import org.bouncycastle.x509.X509CertificatePair;

public class LDAPStoreHelper {
    private static String LDAP_PROVIDER;
    private static String REFERRALS_IGNORE;
    private static final String SEARCH_SECURITY_LEVEL;
    private static final String URL_CONTEXT_PREFIX;
    private Map cacheMap;
    private static int cacheSize;
    private static long lifeTime;
    private X509LDAPCertStoreParameters params;

    static {
    }

    public LDAPStoreHelper(X509LDAPCertStoreParameters x509LDAPCertStoreParameters0) {
        this.cacheMap = new HashMap(LDAPStoreHelper.cacheSize);
        this.params = x509LDAPCertStoreParameters0;
    }

    private void addToCache(String s, List list0) {
    }

    private List attrCertSubjectSerialSearch(X509AttributeCertStoreSelector x509AttributeCertStoreSelector0, String[] arr_s, String[] arr_s1, String[] arr_s2) throws StoreException {
    }

    private List cRLIssuerSearch(X509CRLStoreSelector x509CRLStoreSelector0, String[] arr_s, String[] arr_s1, String[] arr_s2) throws StoreException {
    }

    private List certSubjectSerialSearch(X509CertStoreSelector x509CertStoreSelector0, String[] arr_s, String[] arr_s1, String[] arr_s2) throws StoreException {
    }

    private DirContext connectLDAP() throws NamingException {
    }

    private Set createAttributeCertificates(List list0, X509AttributeCertStoreSelector x509AttributeCertStoreSelector0) throws StoreException {
    }

    private Set createCRLs(List list0, X509CRLStoreSelector x509CRLStoreSelector0) throws StoreException {
    }

    private Set createCerts(List list0, X509CertStoreSelector x509CertStoreSelector0) throws StoreException {
    }

    private Set createCrossCertificatePairs(List list0, X509CertPairStoreSelector x509CertPairStoreSelector0) throws StoreException {
        X509CertificatePair x509CertificatePair0;
        Set set0 = new HashSet();
        for(int v = 0; v < list0.size(); ++v) {
            try {
                try {
                    X509CertPairParser x509CertPairParser0 = new X509CertPairParser();
                    x509CertPairParser0.engineInit(new ByteArrayInputStream(((byte[])list0.get(v))));
                    x509CertificatePair0 = (X509CertificatePair)x509CertPairParser0.engineRead();
                }
                catch(StreamParsingException unused_ex) {
                    byte[] arr_b = (byte[])list0.get(v);
                    byte[] arr_b1 = (byte[])list0.get(v + 1);
                    ++v;
                    x509CertificatePair0 = new X509CertificatePair(new CertificatePair(Certificate.getInstance(new ASN1InputStream(arr_b).readObject()), Certificate.getInstance(new ASN1InputStream(arr_b1).readObject())));
                }
                if(x509CertPairStoreSelector0.match(x509CertificatePair0)) {
                    set0.add(x509CertificatePair0);
                }
            }
            catch(CertificateParsingException | IOException unused_ex) {
            }
        }
        return set0;
    }

    private List crossCertificatePairSubjectSearch(X509CertPairStoreSelector x509CertPairStoreSelector0, String[] arr_s, String[] arr_s1, String[] arr_s2) throws StoreException {
    }

    public Collection getAACertificates(X509AttributeCertStoreSelector x509AttributeCertStoreSelector0) throws StoreException {
    }

    public Collection getAttributeAuthorityRevocationLists(X509CRLStoreSelector x509CRLStoreSelector0) throws StoreException {
    }

    public Collection getAttributeCertificateAttributes(X509AttributeCertStoreSelector x509AttributeCertStoreSelector0) throws StoreException {
        String[] arr_s = this.splitString(this.params.getAttributeCertificateAttributeAttribute());
        String[] arr_s1 = this.splitString(this.params.getLdapAttributeCertificateAttributeAttributeName());
        String[] arr_s2 = this.splitString(this.params.getAttributeCertificateAttributeSubjectAttributeName());
        Collection collection0 = this.createAttributeCertificates(this.attrCertSubjectSerialSearch(x509AttributeCertStoreSelector0, arr_s, arr_s1, arr_s2), x509AttributeCertStoreSelector0);
        if(((Set)collection0).size() == 0) {
            ((Set)collection0).addAll(this.createAttributeCertificates(this.attrCertSubjectSerialSearch(new X509AttributeCertStoreSelector(), arr_s, arr_s1, arr_s2), x509AttributeCertStoreSelector0));
        }
        return collection0;
    }

    public Collection getAttributeCertificateRevocationLists(X509CRLStoreSelector x509CRLStoreSelector0) throws StoreException {
    }

    public Collection getAttributeDescriptorCertificates(X509AttributeCertStoreSelector x509AttributeCertStoreSelector0) throws StoreException {
    }

    public Collection getAuthorityRevocationLists(X509CRLStoreSelector x509CRLStoreSelector0) throws StoreException {
        String[] arr_s = this.splitString(this.params.getAuthorityRevocationListAttribute());
        String[] arr_s1 = this.splitString(this.params.getLdapAuthorityRevocationListAttributeName());
        String[] arr_s2 = this.splitString(this.params.getAuthorityRevocationListIssuerAttributeName());
        Collection collection0 = this.createCRLs(this.cRLIssuerSearch(x509CRLStoreSelector0, arr_s, arr_s1, arr_s2), x509CRLStoreSelector0);
        if(((Set)collection0).size() == 0) {
            ((Set)collection0).addAll(this.createCRLs(this.cRLIssuerSearch(new X509CRLStoreSelector(), arr_s, arr_s1, arr_s2), x509CRLStoreSelector0));
        }
        return collection0;
    }

    public Collection getCACertificates(X509CertStoreSelector x509CertStoreSelector0) throws StoreException {
    }

    private X500Principal getCertificateIssuer(X509Certificate x509Certificate0) {
    }

    public Collection getCertificateRevocationLists(X509CRLStoreSelector x509CRLStoreSelector0) throws StoreException {
    }

    public Collection getCrossCertificatePairs(X509CertPairStoreSelector x509CertPairStoreSelector0) throws StoreException {
    }

    public Collection getDeltaCertificateRevocationLists(X509CRLStoreSelector x509CRLStoreSelector0) throws StoreException {
    }

    private List getFromCache(String s) {
    }

    private String getSubjectAsString(X509CertStoreSelector x509CertStoreSelector0) {
    }

    public Collection getUserCertificates(X509CertStoreSelector x509CertStoreSelector0) throws StoreException {
    }

    private String parseDN(String s, String s1) {
    }

    private List search(String[] arr_s, String s, String[] arr_s1) throws StoreException {
    }

    private String[] splitString(String s) {
    }
}

