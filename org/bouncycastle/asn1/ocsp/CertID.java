package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class CertID extends ASN1Object {
    AlgorithmIdentifier hashAlgorithm;
    ASN1OctetString issuerKeyHash;
    ASN1OctetString issuerNameHash;
    ASN1Integer serialNumber;

    private CertID(ASN1Sequence aSN1Sequence0) {
    }

    public CertID(AlgorithmIdentifier algorithmIdentifier0, ASN1OctetString aSN1OctetString0, ASN1OctetString aSN1OctetString1, ASN1Integer aSN1Integer0) {
        this.hashAlgorithm = algorithmIdentifier0;
        this.issuerNameHash = aSN1OctetString0;
        this.issuerKeyHash = aSN1OctetString1;
        this.serialNumber = aSN1Integer0;
    }

    public AlgorithmIdentifier getHashAlgorithm() {
    }

    public static CertID getInstance(Object object0) {
        if((object0 instanceof CertID)) {
            return (CertID)object0;
        }
        return object0 == null ? null : new CertID(ASN1Sequence.getInstance(object0));
    }

    public static CertID getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return CertID.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public ASN1OctetString getIssuerKeyHash() {
    }

    public ASN1OctetString getIssuerNameHash() {
    }

    public ASN1Integer getSerialNumber() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

