package org.bouncycastle.asn1.cmc;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.GeneralName;

public class GetCert extends ASN1Object {
    private final GeneralName issuerName;
    private final BigInteger serialNumber;

    private GetCert(ASN1Sequence aSN1Sequence0) {
    }

    public GetCert(GeneralName generalName0, BigInteger bigInteger0) {
    }

    public static GetCert getInstance(Object object0) {
        if((object0 instanceof GetCert)) {
            return (GetCert)object0;
        }
        return object0 == null ? null : new GetCert(ASN1Sequence.getInstance(object0));
    }

    public GeneralName getIssuerName() {
    }

    public BigInteger getSerialNumber() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.issuerName);
        aSN1EncodableVector0.add(new ASN1Integer(this.serialNumber));
        return new DERSequence(aSN1EncodableVector0);
    }
}

