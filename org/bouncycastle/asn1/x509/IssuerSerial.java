package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x500.X500Name;

public class IssuerSerial extends ASN1Object {
    GeneralNames issuer;
    DERBitString issuerUID;
    ASN1Integer serial;

    private IssuerSerial(ASN1Sequence aSN1Sequence0) {
    }

    public IssuerSerial(X500Name x500Name0, BigInteger bigInteger0) {
    }

    public IssuerSerial(GeneralNames generalNames0, BigInteger bigInteger0) {
    }

    public IssuerSerial(GeneralNames generalNames0, ASN1Integer aSN1Integer0) {
        this.issuer = generalNames0;
        this.serial = aSN1Integer0;
    }

    public static IssuerSerial getInstance(Object object0) {
        if((object0 instanceof IssuerSerial)) {
            return (IssuerSerial)object0;
        }
        return object0 == null ? null : new IssuerSerial(ASN1Sequence.getInstance(object0));
    }

    public static IssuerSerial getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public GeneralNames getIssuer() {
    }

    public DERBitString getIssuerUID() {
    }

    public ASN1Integer getSerial() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.issuer);
        aSN1EncodableVector0.add(this.serial);
        DERBitString dERBitString0 = this.issuerUID;
        if(dERBitString0 != null) {
            aSN1EncodableVector0.add(dERBitString0);
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

