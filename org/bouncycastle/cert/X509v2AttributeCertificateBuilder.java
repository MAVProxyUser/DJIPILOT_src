package org.bouncycastle.cert;

import java.math.BigInteger;
import java.util.Date;
import java.util.Locale;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.x509.Attribute;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;
import org.bouncycastle.asn1.x509.V2AttributeCertificateInfoGenerator;
import org.bouncycastle.operator.ContentSigner;

public class X509v2AttributeCertificateBuilder {
    private V2AttributeCertificateInfoGenerator acInfoGen;
    private ExtensionsGenerator extGenerator;

    public X509v2AttributeCertificateBuilder(AttributeCertificateHolder attributeCertificateHolder0, AttributeCertificateIssuer attributeCertificateIssuer0, BigInteger bigInteger0, Date date0, Date date1) {
    }

    public X509v2AttributeCertificateBuilder(AttributeCertificateHolder attributeCertificateHolder0, AttributeCertificateIssuer attributeCertificateIssuer0, BigInteger bigInteger0, Date date0, Date date1, Locale locale0) {
    }

    public X509v2AttributeCertificateBuilder addAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
        this.acInfoGen.addAttribute(new Attribute(aSN1ObjectIdentifier0, new DERSet(aSN1Encodable0)));
        return this;
    }

    public X509v2AttributeCertificateBuilder addAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable[] arr_aSN1Encodable) {
    }

    public X509v2AttributeCertificateBuilder addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) throws CertIOException {
        CertUtils.addExtension(this.extGenerator, aSN1ObjectIdentifier0, z, aSN1Encodable0);
        return this;
    }

    public X509v2AttributeCertificateBuilder addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, byte[] arr_b) throws CertIOException {
    }

    public X509v2AttributeCertificateBuilder addExtension(Extension extension0) throws CertIOException {
    }

    public X509AttributeCertificateHolder build(ContentSigner contentSigner0) {
    }

    public void setIssuerUniqueId(boolean[] arr_z) {
    }
}

