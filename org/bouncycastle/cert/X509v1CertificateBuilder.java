package org.bouncycastle.cert;

import java.math.BigInteger;
import java.util.Date;
import java.util.Locale;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.Time;
import org.bouncycastle.asn1.x509.V1TBSCertificateGenerator;
import org.bouncycastle.operator.ContentSigner;

public class X509v1CertificateBuilder {
    private V1TBSCertificateGenerator tbsGen;

    public X509v1CertificateBuilder(X500Name x500Name0, BigInteger bigInteger0, Date date0, Date date1, Locale locale0, X500Name x500Name1, SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public X509v1CertificateBuilder(X500Name x500Name0, BigInteger bigInteger0, Date date0, Date date1, X500Name x500Name1, SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public X509v1CertificateBuilder(X500Name x500Name0, BigInteger bigInteger0, Time time0, Time time1, X500Name x500Name1, SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public X509CertificateHolder build(ContentSigner contentSigner0) {
    }
}

