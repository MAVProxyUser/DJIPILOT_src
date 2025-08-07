package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.CRLDistPoint;
import org.bouncycastle.asn1.x509.DistributionPoint;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.jcajce.PKIXCRLStoreSelector.Builder;
import org.bouncycastle.jcajce.PKIXCRLStoreSelector;
import org.bouncycastle.jcajce.PKIXCertStoreSelector;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.util.JcaJceHelper;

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

    static void checkCRLsNotEmpty(Set set0, Object object0) throws AnnotatedException {
    }

    protected static Collection findCertificates(PKIXCertStoreSelector pKIXCertStoreSelector0, List list0) throws AnnotatedException {
    }

    static Collection findIssuerCerts(X509Certificate x509Certificate0, List list0, List list1) throws AnnotatedException {
    }

    protected static TrustAnchor findTrustAnchor(X509Certificate x509Certificate0, Set set0) throws AnnotatedException {
    }

    protected static TrustAnchor findTrustAnchor(X509Certificate x509Certificate0, Set set0, String s) throws AnnotatedException {
    }

    static List getAdditionalStoresFromAltNames(byte[] arr_b, Map map0) throws CertificateParsingException {
    }

    static List getAdditionalStoresFromCRLDistributionPoint(CRLDistPoint cRLDistPoint0, Map map0) throws AnnotatedException {
    }

    protected static AlgorithmIdentifier getAlgorithmIdentifier(PublicKey publicKey0) throws CertPathValidatorException {
    }

    protected static void getCRLIssuersFromDistributionPoint(DistributionPoint distributionPoint0, Collection collection0, X509CRLSelector x509CRLSelector0) throws AnnotatedException {
        ArrayList arrayList0 = new ArrayList();
        if(distributionPoint0.getCRLIssuer() == null) {
            goto label_13;
        }
        GeneralName[] arr_generalName = distributionPoint0.getCRLIssuer().getNames();
        int v = 0;
    label_4:
        while(v < arr_generalName.length) {
            if(arr_generalName[v].getTagNo() == 4) {
                try {
                    arrayList0.add(X500Name.getInstance(arr_generalName[v].getName().toASN1Primitive().getEncoded()));
                }
                catch(IOException iOException0) {
                    throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", iOException0);
                }
            }
            ++v;
            continue;
        label_13:
            if(distributionPoint0.getDistributionPoint() == null) {
                throw new AnnotatedException("CRL issuer is omitted from distribution point but no distributionPoint field present.");
            }
            Iterator iterator0 = collection0.iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    break label_4;
                }
                Object object0 = iterator0.next();
                arrayList0.add(object0);
            }
        }
        Iterator iterator1 = arrayList0.iterator();
        while(iterator1.hasNext()) {
            try {
                Object object1 = iterator1.next();
                x509CRLSelector0.addIssuerName(((X500Name)object1).getEncoded());
            }
            catch(IOException iOException1) {
                throw new AnnotatedException("Cannot decode CRL issuer information.", iOException1);
            }
        }
    }

    protected static void getCertStatus(Date date0, X509CRL x509CRL0, Object object0, CertStatus certStatus0) throws AnnotatedException {
    }

    protected static Set getCompleteCRLs(DistributionPoint distributionPoint0, Object object0, Date date0, PKIXExtendedParameters pKIXExtendedParameters0) throws AnnotatedException {
        X509CRLSelector x509CRLSelector0 = new X509CRLSelector();
        try {
            HashSet hashSet0 = new HashSet();
            hashSet0.add(PrincipalUtils.getEncodedIssuerPrincipal(object0));
            CertPathValidatorUtilities.getCRLIssuersFromDistributionPoint(distributionPoint0, hashSet0, x509CRLSelector0);
        }
        catch(AnnotatedException annotatedException0) {
            throw new AnnotatedException("Could not get issuer information from distribution point.", annotatedException0);
        }
        if((object0 instanceof X509Certificate)) {
            x509CRLSelector0.setCertificateChecking(((X509Certificate)object0));
        }
        PKIXCRLStoreSelector pKIXCRLStoreSelector0 = new Builder(x509CRLSelector0).setCompleteCRLEnabled(true).build();
        if(pKIXExtendedParameters0.getDate() != null) {
            date0 = pKIXExtendedParameters0.getDate();
        }
        List list0 = pKIXExtendedParameters0.getCertStores();
        Set set0 = CertPathValidatorUtilities.CRL_UTIL.findCRLs(pKIXCRLStoreSelector0, date0, list0, pKIXExtendedParameters0.getCRLStores());
        CertPathValidatorUtilities.checkCRLsNotEmpty(set0, object0);
        return set0;
    }

    protected static Set getDeltaCRLs(Date date0, X509CRL x509CRL0, List list0, List list1) throws AnnotatedException {
    }

    protected static ASN1Primitive getExtensionValue(X509Extension x509Extension0, String s) throws AnnotatedException {
    }

    protected static PublicKey getNextWorkingKey(List list0, int v, JcaJceHelper jcaJceHelper0) throws CertPathValidatorException {
        PublicKey publicKey1;
        PublicKey publicKey0 = ((Certificate)list0.get(v)).getPublicKey();
        if(!(publicKey0 instanceof DSAPublicKey)) {
            return publicKey0;
        }
        if(((DSAPublicKey)publicKey0).getParams() != null) {
            return (DSAPublicKey)publicKey0;
        }
        do {
            ++v;
            if(v >= list0.size()) {
                throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
            }
            publicKey1 = ((X509Certificate)list0.get(v)).getPublicKey();
            if(!(publicKey1 instanceof DSAPublicKey)) {
                throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
            }
        }
        while(((DSAPublicKey)publicKey1).getParams() == null);
        DSAParams dSAParams0 = ((DSAPublicKey)publicKey1).getParams();
        DSAPublicKeySpec dSAPublicKeySpec0 = new DSAPublicKeySpec(((DSAPublicKey)publicKey0).getY(), dSAParams0.getP(), dSAParams0.getQ(), dSAParams0.getG());
        try {
            return jcaJceHelper0.createKeyFactory("DSA").generatePublic(dSAPublicKeySpec0);
        }
        catch(Exception exception0) {
            throw new RuntimeException(exception0.getMessage());
        }
        throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
    }

    private static ASN1Primitive getObject(String s, byte[] arr_b) throws AnnotatedException {
    }

    protected static final Set getQualifierSet(ASN1Sequence aSN1Sequence0) throws CertPathValidatorException {
    }

    private static BigInteger getSerialNumber(Object object0) {
    }

    protected static Date getValidCertDateFromValidityModel(PKIXExtendedParameters pKIXExtendedParameters0, CertPath certPath0, int v) throws AnnotatedException {
    }

    protected static Date getValidDate(PKIXExtendedParameters pKIXExtendedParameters0) {
    }

    protected static boolean isAnyPolicy(Set set0) {
    }

    private static boolean isDeltaCRL(X509CRL x509CRL0) {
        Set set0 = x509CRL0.getCriticalExtensionOIDs();
        return set0 == null ? false : set0.contains(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
    }

    protected static boolean isSelfIssued(X509Certificate x509Certificate0) {
    }

    protected static void prepareNextCertB1(int v, List[] arr_list, String s, Map map0, X509Certificate x509Certificate0) throws AnnotatedException, CertPathValidatorException {
    }

    protected static PKIXPolicyNode prepareNextCertB2(int v, List[] arr_list, String s, PKIXPolicyNode pKIXPolicyNode0) {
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
    }

    private static void removePolicyNodeRecurse(List[] arr_list, PKIXPolicyNode pKIXPolicyNode0) {
    }

    protected static void verifyX509Certificate(X509Certificate x509Certificate0, PublicKey publicKey0, String s) throws GeneralSecurityException {
        if(s == null) {
            x509Certificate0.verify(publicKey0);
            return;
        }
        x509Certificate0.verify(publicKey0, s);
    }
}

