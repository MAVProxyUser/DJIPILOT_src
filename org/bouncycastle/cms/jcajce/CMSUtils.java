package org.bouncycastle.cms.jcajce;

import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.cms.CMSException;

class CMSUtils {
    private static final Set ecAlgs;
    private static final Set mqvAlgs;

    static {
    }

    static EnvelopedDataHelper createContentHelper(String s) {
    }

    static EnvelopedDataHelper createContentHelper(Provider provider0) {
    }

    static ASN1Encodable extractParameters(AlgorithmParameters algorithmParameters0) throws CMSException {
    }

    static IssuerAndSerialNumber getIssuerAndSerialNumber(X509Certificate x509Certificate0) throws CertificateEncodingException {
    }

    static byte[] getSubjectKeyId(X509Certificate x509Certificate0) {
    }

    static boolean isEC(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static boolean isMQV(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static boolean isRFC2631(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        return (aSN1ObjectIdentifier0.equals(PKCSObjectIdentifiers.id_alg_ESDH)) || (aSN1ObjectIdentifier0.equals(PKCSObjectIdentifiers.id_alg_SSDH));
    }

    static void loadParameters(AlgorithmParameters algorithmParameters0, ASN1Encodable aSN1Encodable0) throws CMSException {
    }
}

