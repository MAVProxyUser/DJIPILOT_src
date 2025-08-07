package org.bouncycastle.asn1.cms;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.X509CertificateStructure;
import org.bouncycastle.asn1.x509.X509Name;

public class IssuerAndSerialNumber extends ASN1Object {
    private X500Name name;
    private ASN1Integer serialNumber;

    public IssuerAndSerialNumber(ASN1Sequence aSN1Sequence0) {
    }

    public IssuerAndSerialNumber(X500Name x500Name0, BigInteger bigInteger0) {
    }

    public IssuerAndSerialNumber(Certificate certificate0) {
    }

    public IssuerAndSerialNumber(X509CertificateStructure x509CertificateStructure0) {
    }

    public IssuerAndSerialNumber(X509Name x509Name0, BigInteger bigInteger0) {
        this.name = X500Name.getInstance(x509Name0);
        this.serialNumber = new ASN1Integer(bigInteger0);
    }

    public IssuerAndSerialNumber(X509Name x509Name0, ASN1Integer aSN1Integer0) {
    }

    public static IssuerAndSerialNumber getInstance(Object object0) {
    }

    public X500Name getName() {
    }

    public ASN1Integer getSerialNumber() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

