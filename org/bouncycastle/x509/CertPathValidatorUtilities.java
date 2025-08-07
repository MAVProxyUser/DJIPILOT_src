package org.bouncycastle.x509;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateParsingException;
import java.security.cert.PKIXParameters;
import java.security.cert.PolicyQualifierInfo;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.CRLDistPoint;
import org.bouncycastle.asn1.x509.DistributionPoint;
import org.bouncycastle.jcajce.PKIXCertStoreSelector;
import org.bouncycastle.jce.X509LDAPCertStoreParameters.Builder;
import org.bouncycastle.jce.X509LDAPCertStoreParameters;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.jce.provider.AnnotatedException;
import org.bouncycastle.jce.provider.PKIXPolicyNode;

class CertPathValidatorUtilities {
    protected static final String ANY_POLICY;
    protected static final String AUTHORITY_KEY_IDENTIFIER;
    protected static final String BASIC_CONSTRAINTS;
    protected static final String CERTIFICATE_POLICIES;
    protected static final String CRL_DISTRIBUTION_POINTS;
    protected static final String CRL_NUMBER;
    protected static final int CRL_SIGN;
    protected static final PKIXCRLUtil CRL_UTIL;
    protected static final String DELTA_CRL_INDICATOR;
    protected static final String FRESHEST_CRL;
    protected static final String INHIBIT_ANY_POLICY;
    protected static final String ISSUING_DISTRIBUTION_POINT;
    protected static final int KEY_CERT_SIGN;
    protected static final String KEY_USAGE;
    protected static final String NAME_CONSTRAINTS;
    protected static final String POLICY_CONSTRAINTS;
    protected static final String POLICY_MAPPINGS;
    protected static final String SUBJECT_ALTERNATIVE_NAME;
    protected static final String[] crlReasons;

    static {
    }

    protected static void addAdditionalStoreFromLocation(String s, ExtendedPKIXParameters extendedPKIXParameters0) {
        String s3;
        if(extendedPKIXParameters0.isAdditionalLocationsEnabled()) {
            try {
                if(s.startsWith("ldap://")) {
                    String s1 = s.substring(7);
                    String s2 = null;
                    if(s1.indexOf("/") == -1) {
                        s3 = "ldap://" + s1;
                    }
                    else {
                        s2 = s1.substring(s1.indexOf("/"));
                        s3 = "ldap://" + s1.substring(0, s1.indexOf("/"));
                    }
                    X509LDAPCertStoreParameters x509LDAPCertStoreParameters0 = new Builder(s3, s2).build();
                    extendedPKIXParameters0.addAdditionalStore(X509Store.getInstance("CERTIFICATE/LDAP", x509LDAPCertStoreParameters0, "BC"));
                    extendedPKIXParameters0.addAdditionalStore(X509Store.getInstance("CRL/LDAP", x509LDAPCertStoreParameters0, "BC"));
                    extendedPKIXParameters0.addAdditionalStore(X509Store.getInstance("ATTRIBUTECERTIFICATE/LDAP", x509LDAPCertStoreParameters0, "BC"));
                    extendedPKIXParameters0.addAdditionalStore(X509Store.getInstance("CERTIFICATEPAIR/LDAP", x509LDAPCertStoreParameters0, "BC"));
                    return;
                }
            }
            catch(Exception unused_ex) {
                throw new RuntimeException("Exception adding X.509 stores.");
            }
        }
    }

    protected static void addAdditionalStoresFromAltNames(X509Certificate x509Certificate0, ExtendedPKIXParameters extendedPKIXParameters0) throws CertificateParsingException {
    }

    protected static void addAdditionalStoresFromCRLDistributionPoint(CRLDistPoint cRLDistPoint0, ExtendedPKIXParameters extendedPKIXParameters0) throws AnnotatedException {
    }

    protected static Collection findCertificates(PKIXCertStoreSelector pKIXCertStoreSelector0, List list0) throws AnnotatedException {
    }

    protected static Collection findCertificates(X509AttributeCertStoreSelector x509AttributeCertStoreSelector0, List list0) throws AnnotatedException {
    }

    protected static Collection findCertificates(X509CertStoreSelector x509CertStoreSelector0, List list0) throws AnnotatedException {
    }

    static Collection findIssuerCerts(X509Certificate x509Certificate0, List list0, List list1) throws AnnotatedException {
    }

    protected static TrustAnchor findTrustAnchor(X509Certificate x509Certificate0, Set set0) throws AnnotatedException {
        return CertPathValidatorUtilities.findTrustAnchor(x509Certificate0, set0, null);
    }

    protected static TrustAnchor findTrustAnchor(X509Certificate x509Certificate0, Set set0, String s) throws AnnotatedException {
    }

    protected static AlgorithmIdentifier getAlgorithmIdentifier(PublicKey publicKey0) throws CertPathValidatorException {
    }

    protected static void getCRLIssuersFromDistributionPoint(DistributionPoint distributionPoint0, Collection collection0, X509CRLSelector x509CRLSelector0, ExtendedPKIXParameters extendedPKIXParameters0) throws AnnotatedException {
    }

    protected static void getCertStatus(Date date0, X509CRL x509CRL0, Object object0, CertStatus certStatus0) throws AnnotatedException {
    }

    protected static Set getCompleteCRLs(DistributionPoint distributionPoint0, Object object0, Date date0, ExtendedPKIXParameters extendedPKIXParameters0) throws AnnotatedException {
    }

    protected static Set getDeltaCRLs(Date date0, ExtendedPKIXParameters extendedPKIXParameters0, X509CRL x509CRL0) throws AnnotatedException {
    }

    protected static X500Principal getEncodedIssuerPrincipal(Object object0) {
    }

    protected static ASN1Primitive getExtensionValue(X509Extension x509Extension0, String s) throws AnnotatedException {
        byte[] arr_b = x509Extension0.getExtensionValue(s);
        return arr_b == null ? null : CertPathValidatorUtilities.getObject(s, arr_b);
    }

    protected static X500Principal getIssuerPrincipal(X509CRL x509CRL0) {
    }

    protected static PublicKey getNextWorkingKey(List list0, int v) throws CertPathValidatorException {
    }

    private static ASN1Primitive getObject(String s, byte[] arr_b) throws AnnotatedException {
    }

    protected static final Set getQualifierSet(ASN1Sequence aSN1Sequence0) throws CertPathValidatorException {
        Set set0 = new HashSet();
        if(aSN1Sequence0 == null) {
            return set0;
        }
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        ASN1OutputStream aSN1OutputStream0 = new ASN1OutputStream(byteArrayOutputStream0);
        Enumeration enumeration0 = aSN1Sequence0.getObjects();
        while(enumeration0.hasMoreElements()) {
            try {
                aSN1OutputStream0.writeObject(((ASN1Encodable)enumeration0.nextElement()));
                set0.add(new PolicyQualifierInfo(byteArrayOutputStream0.toByteArray()));
            }
            catch(IOException iOException0) {
                throw new ExtCertPathValidatorException("Policy qualifier info cannot be decoded.", iOException0);
            }
            byteArrayOutputStream0.reset();
        }
        return set0;
    }

    private static BigInteger getSerialNumber(Object object0) {
    }

    protected static X500Principal getSubjectPrincipal(X509Certificate x509Certificate0) {
    }

    protected static Date getValidCertDateFromValidityModel(ExtendedPKIXParameters extendedPKIXParameters0, CertPath certPath0, int v) throws AnnotatedException {
    }

    protected static Date getValidDate(PKIXParameters pKIXParameters0) {
    }

    protected static boolean isAnyPolicy(Set set0) {
    }

    private static boolean isDeltaCRL(X509CRL x509CRL0) {
    }

    static boolean isIndirectCRL(X509CRL x509CRL0) throws CRLException {
    }

    protected static boolean isSelfIssued(X509Certificate x509Certificate0) {
    }

    protected static void prepareNextCertB1(int v, List[] arr_list, String s, Map map0, X509Certificate x509Certificate0) throws AnnotatedException, CertPathValidatorException {
    }

    protected static PKIXPolicyNode prepareNextCertB2(int v, List[] arr_list, String s, PKIXPolicyNode pKIXPolicyNode0) {
        Iterator iterator0 = arr_list[v].iterator();
    label_1:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            PKIXPolicyNode pKIXPolicyNode1 = (PKIXPolicyNode)object0;
            if(!pKIXPolicyNode1.getValidPolicy().equals(s)) {
                continue;
            }
            ((PKIXPolicyNode)pKIXPolicyNode1.getParent()).removeChild(pKIXPolicyNode1);
            iterator0.remove();
            int v1 = v - 1;
            while(true) {
                if(v1 < 0) {
                    continue label_1;
                }
                List list0 = arr_list[v1];
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    PKIXPolicyNode pKIXPolicyNode2 = (PKIXPolicyNode)list0.get(v2);
                    if(!pKIXPolicyNode2.hasChildren()) {
                        pKIXPolicyNode0 = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode0, arr_list, pKIXPolicyNode2);
                        if(pKIXPolicyNode0 == null) {
                            break;
                        }
                    }
                }
                --v1;
            }
        }
        return pKIXPolicyNode0;
    }

    protected static boolean processCertD1i(int v, List[] arr_list, ASN1ObjectIdentifier aSN1ObjectIdentifier0, Set set0) {
    }

    protected static void processCertD1ii(int v, List[] arr_list, ASN1ObjectIdentifier aSN1ObjectIdentifier0, Set set0) {
        List list0 = arr_list[v - 1];
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            PKIXPolicyNode pKIXPolicyNode0 = (PKIXPolicyNode)list0.get(v1);
            if("2.5.29.32.0".equals(pKIXPolicyNode0.getValidPolicy())) {
                HashSet hashSet0 = new HashSet();
                hashSet0.add(aSN1ObjectIdentifier0.getId());
                PKIXPolicyNode pKIXPolicyNode1 = new PKIXPolicyNode(new ArrayList(), v, hashSet0, pKIXPolicyNode0, set0, aSN1ObjectIdentifier0.getId(), false);
                pKIXPolicyNode0.addChild(pKIXPolicyNode1);
                arr_list[v].add(pKIXPolicyNode1);
                return;
            }
        }
    }

    protected static PKIXPolicyNode removePolicyNode(PKIXPolicyNode pKIXPolicyNode0, List[] arr_list, PKIXPolicyNode pKIXPolicyNode1) {
        PKIXPolicyNode pKIXPolicyNode2 = (PKIXPolicyNode)pKIXPolicyNode1.getParent();
        if(pKIXPolicyNode0 == null) {
            return null;
        }
        if(pKIXPolicyNode2 == null) {
            for(int v = 0; v < arr_list.length; ++v) {
                arr_list[v] = new ArrayList();
            }
            return null;
        }
        pKIXPolicyNode2.removeChild(pKIXPolicyNode1);
        CertPathValidatorUtilities.removePolicyNodeRecurse(arr_list, pKIXPolicyNode1);
        return pKIXPolicyNode0;
    }

    private static void removePolicyNodeRecurse(List[] arr_list, PKIXPolicyNode pKIXPolicyNode0) {
    }

    protected static void verifyX509Certificate(X509Certificate x509Certificate0, PublicKey publicKey0, String s) throws GeneralSecurityException {
    }
}

