package org.bouncycastle.cert;

import java.math.BigInteger;
import java.util.Date;
import java.util.Locale;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.Time;
import org.bouncycastle.asn1.x509.V3TBSCertificateGenerator;
import org.bouncycastle.operator.ContentSigner;

public class X509v3CertificateBuilder {
    private ExtensionsGenerator extGenerator;
    private V3TBSCertificateGenerator tbsGen;

    public X509v3CertificateBuilder(X500Name x500Name0, BigInteger bigInteger0, Date date0, Date date1, Locale locale0, X500Name x500Name1, SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public X509v3CertificateBuilder(X500Name x500Name0, BigInteger bigInteger0, Date date0, Date date1, X500Name x500Name1, SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public X509v3CertificateBuilder(X500Name x500Name0, BigInteger bigInteger0, Time time0, Time time1, X500Name x500Name1, SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public X509v3CertificateBuilder addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) throws CertIOException {
    }

    public X509v3CertificateBuilder addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, byte[] arr_b) throws CertIOException {
    }

    public X509v3CertificateBuilder addExtension(Extension extension0) throws CertIOException {
    }

    public X509CertificateHolder build(ContentSigner contentSigner0) {
    }

    public X509v3CertificateBuilder copyAndAddExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, X509CertificateHolder x509CertificateHolder0) {
    }

    public X509v3CertificateBuilder setIssuerUniqueID(boolean[] arr_z) {
    }

    public X509v3CertificateBuilder setSubjectUniqueID(boolean[] arr_z) {
    }
}

