package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.DistributionPoint;
import org.bouncycastle.asn1.x509.PolicyInformation;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;

class RFC3280CertPathUtilities {
    public static final String ANY_POLICY;
    public static final String AUTHORITY_KEY_IDENTIFIER;
    public static final String BASIC_CONSTRAINTS;
    public static final String CERTIFICATE_POLICIES;
    public static final String CRL_DISTRIBUTION_POINTS;
    public static final String CRL_NUMBER;
    protected static final int CRL_SIGN;
    private static final PKIXCRLUtil CRL_UTIL;
    public static final String DELTA_CRL_INDICATOR;
    public static final String FRESHEST_CRL;
    public static final String INHIBIT_ANY_POLICY;
    public static final String ISSUING_DISTRIBUTION_POINT;
    protected static final int KEY_CERT_SIGN;
    public static final String KEY_USAGE;
    public static final String NAME_CONSTRAINTS;
    public static final String POLICY_CONSTRAINTS;
    public static final String POLICY_MAPPINGS;
    public static final String SUBJECT_ALTERNATIVE_NAME;
    protected static final String[] crlReasons;

    static {
    }

    private static void checkCRL(DistributionPoint distributionPoint0, PKIXExtendedParameters pKIXExtendedParameters0, X509Certificate x509Certificate0, Date date0, X509Certificate x509Certificate1, PublicKey publicKey0, CertStatus certStatus0, ReasonsMask reasonsMask0, List list0, JcaJceHelper jcaJceHelper0) throws AnnotatedException {
    }

    protected static void checkCRLs(PKIXExtendedParameters pKIXExtendedParameters0, X509Certificate x509Certificate0, Date date0, X509Certificate x509Certificate1, PublicKey publicKey0, List list0, JcaJceHelper jcaJceHelper0) throws AnnotatedException {
    }

    protected static PKIXPolicyNode prepareCertB(CertPath certPath0, int v, List[] arr_list, PKIXPolicyNode pKIXPolicyNode0, int v1) throws CertPathValidatorException {
    }

    protected static void prepareNextCertA(CertPath certPath0, int v) throws CertPathValidatorException {
    }

    protected static void prepareNextCertG(CertPath certPath0, int v, PKIXNameConstraintValidator pKIXNameConstraintValidator0) throws CertPathValidatorException {
    }

    protected static int prepareNextCertH1(CertPath certPath0, int v, int v1) {
    }

    protected static int prepareNextCertH2(CertPath certPath0, int v, int v1) {
    }

    protected static int prepareNextCertH3(CertPath certPath0, int v, int v1) {
        return (CertPathValidatorUtilities.isSelfIssued(((X509Certificate)certPath0.getCertificates().get(v)))) || v1 == 0 ? v1 : v1 - 1;
    }

    protected static int prepareNextCertI1(CertPath certPath0, int v, int v1) throws CertPathValidatorException {
    }

    protected static int prepareNextCertI2(CertPath certPath0, int v, int v1) throws CertPathValidatorException {
    }

    protected static int prepareNextCertJ(CertPath certPath0, int v, int v1) throws CertPathValidatorException {
    }

    protected static void prepareNextCertK(CertPath certPath0, int v) throws CertPathValidatorException {
    }

    protected static int prepareNextCertL(CertPath certPath0, int v, int v1) throws CertPathValidatorException {
    }

    protected static int prepareNextCertM(CertPath certPath0, int v, int v1) throws CertPathValidatorException {
        BasicConstraints basicConstraints0;
        X509Certificate x509Certificate0 = (X509Certificate)certPath0.getCertificates().get(v);
        try {
            basicConstraints0 = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue(x509Certificate0, RFC3280CertPathUtilities.BASIC_CONSTRAINTS));
        }
        catch(Exception exception0) {
            throw new ExtCertPathValidatorException("Basic constraints extension cannot be decoded.", exception0, certPath0, v);
        }
        if(basicConstraints0 != null) {
            BigInteger bigInteger0 = basicConstraints0.getPathLenConstraint();
            if(bigInteger0 != null) {
                int v2 = bigInteger0.intValue();
                return v2 >= v1 ? v1 : v2;
            }
        }
        return v1;
    }

    protected static void prepareNextCertN(CertPath certPath0, int v) throws CertPathValidatorException {
    }

    protected static void prepareNextCertO(CertPath certPath0, int v, Set set0, List list0) throws CertPathValidatorException {
    }

    protected static Set processCRLA1i(Date date0, PKIXExtendedParameters pKIXExtendedParameters0, X509Certificate x509Certificate0, X509CRL x509CRL0) throws AnnotatedException {
    }

    protected static Set[] processCRLA1ii(Date date0, PKIXExtendedParameters pKIXExtendedParameters0, X509Certificate x509Certificate0, X509CRL x509CRL0) throws AnnotatedException {
    }

    protected static void processCRLB1(DistributionPoint distributionPoint0, Object object0, X509CRL x509CRL0) throws AnnotatedException {
    }

    protected static void processCRLB2(DistributionPoint distributionPoint0, Object object0, X509CRL x509CRL0) throws AnnotatedException {
    }

    protected static void processCRLC(X509CRL x509CRL0, X509CRL x509CRL1, PKIXExtendedParameters pKIXExtendedParameters0) throws AnnotatedException {
    }

    protected static ReasonsMask processCRLD(X509CRL x509CRL0, DistributionPoint distributionPoint0) throws AnnotatedException {
    }

    protected static Set processCRLF(X509CRL x509CRL0, Object object0, X509Certificate x509Certificate0, PublicKey publicKey0, PKIXExtendedParameters pKIXExtendedParameters0, List list0, JcaJceHelper jcaJceHelper0) throws AnnotatedException {
    }

    protected static PublicKey processCRLG(X509CRL x509CRL0, Set set0) throws AnnotatedException {
    }

    protected static X509CRL processCRLH(Set set0, PublicKey publicKey0) throws AnnotatedException {
    }

    protected static void processCRLI(Date date0, X509CRL x509CRL0, Object object0, CertStatus certStatus0, PKIXExtendedParameters pKIXExtendedParameters0) throws AnnotatedException {
    }

    protected static void processCRLJ(Date date0, X509CRL x509CRL0, Object object0, CertStatus certStatus0) throws AnnotatedException {
    }

    protected static void processCertA(CertPath certPath0, PKIXExtendedParameters pKIXExtendedParameters0, int v, PublicKey publicKey0, boolean z, X500Name x500Name0, X509Certificate x509Certificate0, JcaJceHelper jcaJceHelper0) throws ExtCertPathValidatorException {
        List list0 = certPath0.getCertificates();
        X509Certificate x509Certificate1 = (X509Certificate)list0.get(v);
        if(!z) {
            try {
                CertPathValidatorUtilities.verifyX509Certificate(x509Certificate1, publicKey0, pKIXExtendedParameters0.getSigProvider());
            }
            catch(GeneralSecurityException generalSecurityException0) {
                throw new ExtCertPathValidatorException("Could not validate certificate signature.", generalSecurityException0, certPath0, v);
            }
        }
        try {
            x509Certificate1.checkValidity(CertPathValidatorUtilities.getValidCertDateFromValidityModel(pKIXExtendedParameters0, certPath0, v));
        }
        catch(CertificateExpiredException certificateExpiredException0) {
            throw new ExtCertPathValidatorException("Could not validate certificate: " + certificateExpiredException0.getMessage(), certificateExpiredException0, certPath0, v);
        }
        catch(CertificateNotYetValidException certificateNotYetValidException0) {
            throw new ExtCertPathValidatorException("Could not validate certificate: " + certificateNotYetValidException0.getMessage(), certificateNotYetValidException0, certPath0, v);
        }
        catch(AnnotatedException annotatedException0) {
            throw new ExtCertPathValidatorException("Could not validate time of certificate.", annotatedException0, certPath0, v);
        }
        if(pKIXExtendedParameters0.isRevocationEnabled()) {
            try {
                RFC3280CertPathUtilities.checkCRLs(pKIXExtendedParameters0, x509Certificate1, CertPathValidatorUtilities.getValidCertDateFromValidityModel(pKIXExtendedParameters0, certPath0, v), x509Certificate0, publicKey0, list0, jcaJceHelper0);
            }
            catch(AnnotatedException annotatedException1) {
                Throwable throwable0 = annotatedException1.getCause() == null ? annotatedException1 : annotatedException1.getCause();
                throw new ExtCertPathValidatorException(annotatedException1.getMessage(), throwable0, certPath0, v);
            }
        }
        if(PrincipalUtils.getEncodedIssuerPrincipal(x509Certificate1).equals(x500Name0)) {
            return;
        }
        throw new ExtCertPathValidatorException("IssuerName(" + PrincipalUtils.getEncodedIssuerPrincipal(x509Certificate1) + ") does not match SubjectName(" + x500Name0 + ") of signing certificate.", null, certPath0, v);
    }

    protected static void processCertBC(CertPath certPath0, int v, PKIXNameConstraintValidator pKIXNameConstraintValidator0) throws CertPathValidatorException {
    }

    protected static PKIXPolicyNode processCertD(CertPath certPath0, int v, Set set0, PKIXPolicyNode pKIXPolicyNode0, List[] arr_list, int v1) throws CertPathValidatorException {
        String s;
        Set set1;
        ASN1Sequence aSN1Sequence0;
        List list0 = certPath0.getCertificates();
        X509Certificate x509Certificate0 = (X509Certificate)list0.get(v);
        int v2 = list0.size();
        int v3 = v2 - v;
        try {
            aSN1Sequence0 = DERSequence.getInstance(CertPathValidatorUtilities.getExtensionValue(x509Certificate0, "2.5.29.32"));
        }
        catch(AnnotatedException annotatedException0) {
            throw new ExtCertPathValidatorException("Could not read certificate policies extension from certificate.", annotatedException0, certPath0, v);
        }
        if(aSN1Sequence0 != null && pKIXPolicyNode0 != null) {
            Enumeration enumeration0 = aSN1Sequence0.getObjects();
            HashSet hashSet0 = new HashSet();
            while(enumeration0.hasMoreElements()) {
                PolicyInformation policyInformation0 = PolicyInformation.getInstance(enumeration0.nextElement());
                ASN1ObjectIdentifier aSN1ObjectIdentifier0 = policyInformation0.getPolicyIdentifier();
                hashSet0.add(aSN1ObjectIdentifier0.getId());
                if("2.5.29.32.0".equals(aSN1ObjectIdentifier0.getId())) {
                    continue;
                }
                try {
                    set1 = CertPathValidatorUtilities.getQualifierSet(policyInformation0.getPolicyQualifiers());
                }
                catch(CertPathValidatorException certPathValidatorException0) {
                    throw new ExtCertPathValidatorException("Policy qualifier info set could not be build.", certPathValidatorException0, certPath0, v);
                }
                if(CertPathValidatorUtilities.processCertD1i(v3, arr_list, aSN1ObjectIdentifier0, set1)) {
                    continue;
                }
                CertPathValidatorUtilities.processCertD1ii(v3, arr_list, aSN1ObjectIdentifier0, set1);
            }
            if(!set0.isEmpty() && !set0.contains("2.5.29.32.0")) {
                Iterator iterator0 = set0.iterator();
                HashSet hashSet1 = new HashSet();
                while(iterator0.hasNext()) {
                    Object object0 = iterator0.next();
                    if(!hashSet0.contains(object0)) {
                        continue;
                    }
                    hashSet1.add(object0);
                }
                set0.clear();
                set0.addAll(hashSet1);
            }
            else {
                set0.clear();
                set0.addAll(hashSet0);
            }
            if(v1 > 0 || v3 < v2 && (CertPathValidatorUtilities.isSelfIssued(x509Certificate0))) {
                Enumeration enumeration1 = aSN1Sequence0.getObjects();
            label_38:
                while(enumeration1.hasMoreElements()) {
                    PolicyInformation policyInformation1 = PolicyInformation.getInstance(enumeration1.nextElement());
                    if(!"2.5.29.32.0".equals(policyInformation1.getPolicyIdentifier().getId())) {
                        continue;
                    }
                    Set set2 = CertPathValidatorUtilities.getQualifierSet(policyInformation1.getPolicyQualifiers());
                    List list1 = arr_list[v3 - 1];
                    int v4 = 0;
                    while(true) {
                        if(v4 >= list1.size()) {
                            break label_38;
                        }
                        PKIXPolicyNode pKIXPolicyNode1 = (PKIXPolicyNode)list1.get(v4);
                        for(Object object1: pKIXPolicyNode1.getExpectedPolicies()) {
                            if((object1 instanceof String)) {
                                s = (String)object1;
                            }
                            else {
                                if(!(object1 instanceof ASN1ObjectIdentifier)) {
                                    continue;
                                }
                                s = ((ASN1ObjectIdentifier)object1).getId();
                            }
                            Iterator iterator2 = pKIXPolicyNode1.getChildren();
                            int v5 = 0;
                            while(iterator2.hasNext()) {
                                Object object2 = iterator2.next();
                                if(!s.equals(((PKIXPolicyNode)object2).getValidPolicy())) {
                                    continue;
                                }
                                v5 = 1;
                            }
                            if(v5 != 0) {
                                continue;
                            }
                            HashSet hashSet2 = new HashSet();
                            hashSet2.add(s);
                            PKIXPolicyNode pKIXPolicyNode2 = new PKIXPolicyNode(new ArrayList(), v3, hashSet2, pKIXPolicyNode1, set2, s, false);
                            pKIXPolicyNode1.addChild(pKIXPolicyNode2);
                            arr_list[v3].add(pKIXPolicyNode2);
                        }
                        ++v4;
                    }
                }
            }
            int v6 = v3 - 1;
            PKIXPolicyNode pKIXPolicyNode3 = pKIXPolicyNode0;
            while(v6 >= 0) {
                List list2 = arr_list[v6];
                PKIXPolicyNode pKIXPolicyNode4 = pKIXPolicyNode3;
                for(int v7 = 0; v7 < list2.size(); ++v7) {
                    PKIXPolicyNode pKIXPolicyNode5 = (PKIXPolicyNode)list2.get(v7);
                    if(!pKIXPolicyNode5.hasChildren()) {
                        pKIXPolicyNode4 = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode4, arr_list, pKIXPolicyNode5);
                        if(pKIXPolicyNode4 == null) {
                            break;
                        }
                    }
                }
                pKIXPolicyNode3 = pKIXPolicyNode4;
                --v6;
            }
            Set set3 = x509Certificate0.getCriticalExtensionOIDs();
            if(set3 != null) {
                boolean z = set3.contains("2.5.29.32");
                List list3 = arr_list[v3];
                for(int v8 = 0; v8 < list3.size(); ++v8) {
                    ((PKIXPolicyNode)list3.get(v8)).setCritical(z);
                }
            }
            return pKIXPolicyNode3;
        }
        return null;
    }

    protected static PKIXPolicyNode processCertE(CertPath certPath0, int v, PKIXPolicyNode pKIXPolicyNode0) throws CertPathValidatorException {
    }

    protected static void processCertF(CertPath certPath0, int v, PKIXPolicyNode pKIXPolicyNode0, int v1) throws CertPathValidatorException {
        if(v1 <= 0 && pKIXPolicyNode0 == null) {
            throw new ExtCertPathValidatorException("No valid policy tree found when one expected.", null, certPath0, v);
        }
    }

    protected static int wrapupCertA(int v, X509Certificate x509Certificate0) {
    }

    protected static int wrapupCertB(CertPath certPath0, int v, int v1) throws CertPathValidatorException {
    }

    protected static void wrapupCertF(CertPath certPath0, int v, List list0, Set set0) throws CertPathValidatorException {
    }

    protected static PKIXPolicyNode wrapupCertG(CertPath certPath0, PKIXExtendedParameters pKIXExtendedParameters0, Set set0, int v, List[] arr_list, PKIXPolicyNode pKIXPolicyNode0, Set set1) throws CertPathValidatorException {
    }
}

