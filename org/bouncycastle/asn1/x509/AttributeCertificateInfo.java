package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;

public class AttributeCertificateInfo extends ASN1Object {
    private AttCertValidityPeriod attrCertValidityPeriod;
    private ASN1Sequence attributes;
    private Extensions extensions;
    private Holder holder;
    private AttCertIssuer issuer;
    private DERBitString issuerUniqueID;
    private ASN1Integer serialNumber;
    private AlgorithmIdentifier signature;
    private ASN1Integer version;

    private AttributeCertificateInfo(ASN1Sequence aSN1Sequence0) {
    }

    public AttCertValidityPeriod getAttrCertValidityPeriod() {
    }

    public ASN1Sequence getAttributes() {
    }

    public Extensions getExtensions() {
    }

    public Holder getHolder() {
    }

    public static AttributeCertificateInfo getInstance(Object object0) {
    }

    public static AttributeCertificateInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public AttCertIssuer getIssuer() {
    }

    public DERBitString getIssuerUniqueID() {
    }

    public ASN1Integer getSerialNumber() {
    }

    public AlgorithmIdentifier getSignature() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

