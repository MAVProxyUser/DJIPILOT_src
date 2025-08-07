package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;

public class DistributionPoint extends ASN1Object {
    GeneralNames cRLIssuer;
    DistributionPointName distributionPoint;
    ReasonFlags reasons;

    public DistributionPoint(ASN1Sequence aSN1Sequence0) {
    }

    public DistributionPoint(DistributionPointName distributionPointName0, ReasonFlags reasonFlags0, GeneralNames generalNames0) {
        this.distributionPoint = distributionPointName0;
        this.reasons = reasonFlags0;
        this.cRLIssuer = generalNames0;
    }

    private void appendObject(StringBuffer stringBuffer0, String s, String s1, String s2) {
    }

    public GeneralNames getCRLIssuer() {
    }

    public DistributionPointName getDistributionPoint() {
    }

    public static DistributionPoint getInstance(Object object0) {
    }

    public static DistributionPoint getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return DistributionPoint.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public ReasonFlags getReasons() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        DistributionPointName distributionPointName0 = this.distributionPoint;
        if(distributionPointName0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(0, distributionPointName0));
        }
        ReasonFlags reasonFlags0 = this.reasons;
        if(reasonFlags0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 1, reasonFlags0));
        }
        GeneralNames generalNames0 = this.cRLIssuer;
        if(generalNames0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 2, generalNames0));
        }
        return new DERSequence(aSN1EncodableVector0);
    }

    @Override
    public String toString() {
    }
}

