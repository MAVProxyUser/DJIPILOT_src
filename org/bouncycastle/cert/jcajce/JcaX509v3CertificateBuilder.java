package org.bouncycastle.cert.jcajce;

import java.math.BigInteger;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Date;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.Time;
import org.bouncycastle.cert.X509v3CertificateBuilder;

public class JcaX509v3CertificateBuilder extends X509v3CertificateBuilder {
    public JcaX509v3CertificateBuilder(X509Certificate x509Certificate0, BigInteger bigInteger0, Date date0, Date date1, X500Principal x500Principal0, PublicKey publicKey0) {
    }

    public JcaX509v3CertificateBuilder(X509Certificate x509Certificate0, BigInteger bigInteger0, Date date0, Date date1, X500Name x500Name0, PublicKey publicKey0) {
    }

    public JcaX509v3CertificateBuilder(X500Principal x500Principal0, BigInteger bigInteger0, Date date0, Date date1, X500Principal x500Principal1, PublicKey publicKey0) {
    }

    public JcaX509v3CertificateBuilder(X500Name x500Name0, BigInteger bigInteger0, Date date0, Date date1, X500Name x500Name1, PublicKey publicKey0) {
        super(x500Name0, bigInteger0, date0, date1, x500Name1, SubjectPublicKeyInfo.getInstance(publicKey0.getEncoded()));
    }

    public JcaX509v3CertificateBuilder(X500Name x500Name0, BigInteger bigInteger0, Time time0, Time time1, X500Name x500Name1, PublicKey publicKey0) {
    }

    public JcaX509v3CertificateBuilder copyAndAddExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, X509Certificate x509Certificate0) throws CertificateEncodingException {
    }
}

