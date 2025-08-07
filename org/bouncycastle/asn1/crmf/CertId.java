package org.bouncycastle.asn1.crmf;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.GeneralName;

public class CertId extends ASN1Object {
    private GeneralName issuer;
    private ASN1Integer serialNumber;

    private CertId(ASN1Sequence aSN1Sequence0) {
    }

    public CertId(GeneralName generalName0, BigInteger bigInteger0) {
    }

    public CertId(GeneralName generalName0, ASN1Integer aSN1Integer0) {
    }

    public static CertId getInstance(Object object0) {
        if((object0 instanceof CertId)) {
            return (CertId)object0;
        }
        return object0 == null ? null : new CertId(ASN1Sequence.getInstance(object0));
    }

    public static CertId getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public GeneralName getIssuer() {
    }

    public ASN1Integer getSerialNumber() {
        return this.serialNumber;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

