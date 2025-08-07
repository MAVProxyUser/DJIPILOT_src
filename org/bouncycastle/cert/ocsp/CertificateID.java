package org.bouncycastle.cert.ocsp;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ocsp.CertID;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;

public class CertificateID {
    public static final AlgorithmIdentifier HASH_SHA1;
    private final CertID id;

    static {
    }

    public CertificateID(CertID certID0) {
    }

    public CertificateID(DigestCalculator digestCalculator0, X509CertificateHolder x509CertificateHolder0, BigInteger bigInteger0) throws OCSPException {
    }

    private static CertID createCertID(DigestCalculator digestCalculator0, X509CertificateHolder x509CertificateHolder0, ASN1Integer aSN1Integer0) throws OCSPException {
    }

    public static CertificateID deriveCertificateID(CertificateID certificateID0, BigInteger bigInteger0) {
        ASN1OctetString aSN1OctetString0 = certificateID0.id.getIssuerNameHash();
        ASN1OctetString aSN1OctetString1 = certificateID0.id.getIssuerKeyHash();
        return new CertificateID(new CertID(certificateID0.id.getHashAlgorithm(), aSN1OctetString0, aSN1OctetString1, new ASN1Integer(bigInteger0)));
    }

    @Override
    public boolean equals(Object object0) {
    }

    public ASN1ObjectIdentifier getHashAlgOID() {
    }

    public byte[] getIssuerKeyHash() {
    }

    public byte[] getIssuerNameHash() {
    }

    public BigInteger getSerialNumber() {
    }

    @Override
    public int hashCode() {
    }

    public boolean matchesIssuer(X509CertificateHolder x509CertificateHolder0, DigestCalculatorProvider digestCalculatorProvider0) throws OCSPException {
    }

    public CertID toASN1Primitive() {
        return this.id;
    }
}

