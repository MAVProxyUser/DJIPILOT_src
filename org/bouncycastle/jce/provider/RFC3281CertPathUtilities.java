package org.bouncycastle.jce.provider;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.x509.DistributionPoint;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.x509.X509AttributeCertificate;

class RFC3281CertPathUtilities {
    private static final String AUTHORITY_INFO_ACCESS;
    private static final String CRL_DISTRIBUTION_POINTS;
    private static final String NO_REV_AVAIL;
    private static final String TARGET_INFORMATION;

    static {
    }

    protected static void additionalChecks(X509AttributeCertificate x509AttributeCertificate0, Set set0, Set set1) throws CertPathValidatorException {
        for(Object object0: set0) {
            String s = (String)object0;
            if(x509AttributeCertificate0.getAttributes(s) == null) {
                continue;
            }
            throw new CertPathValidatorException("Attribute certificate contains prohibited attribute: " + s + ".");
        }
        for(Object object1: set1) {
            String s1 = (String)object1;
            if(x509AttributeCertificate0.getAttributes(s1) != null) {
                continue;
            }
            throw new CertPathValidatorException("Attribute certificate does not contain necessary attribute: " + s1 + ".");
        }
    }

    private static void checkCRL(DistributionPoint distributionPoint0, X509AttributeCertificate x509AttributeCertificate0, PKIXExtendedParameters pKIXExtendedParameters0, Date date0, X509Certificate x509Certificate0, CertStatus certStatus0, ReasonsMask reasonsMask0, List list0, JcaJceHelper jcaJceHelper0) throws AnnotatedException {
    }

    protected static void checkCRLs(X509AttributeCertificate x509AttributeCertificate0, PKIXExtendedParameters pKIXExtendedParameters0, X509Certificate x509Certificate0, Date date0, List list0, JcaJceHelper jcaJceHelper0) throws CertPathValidatorException {
    }

    protected static CertPath processAttrCert1(X509AttributeCertificate x509AttributeCertificate0, PKIXExtendedParameters pKIXExtendedParameters0) throws CertPathValidatorException {
    }

    protected static CertPathValidatorResult processAttrCert2(CertPath certPath0, PKIXExtendedParameters pKIXExtendedParameters0) throws CertPathValidatorException {
    }

    protected static void processAttrCert3(X509Certificate x509Certificate0, PKIXExtendedParameters pKIXExtendedParameters0) throws CertPathValidatorException {
    }

    protected static void processAttrCert4(X509Certificate x509Certificate0, Set set0) throws CertPathValidatorException {
    }

    protected static void processAttrCert5(X509AttributeCertificate x509AttributeCertificate0, PKIXExtendedParameters pKIXExtendedParameters0) throws CertPathValidatorException {
    }

    protected static void processAttrCert7(X509AttributeCertificate x509AttributeCertificate0, CertPath certPath0, CertPath certPath1, PKIXExtendedParameters pKIXExtendedParameters0, Set set0) throws CertPathValidatorException {
    }
}

