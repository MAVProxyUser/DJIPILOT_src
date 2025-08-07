package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.util.Strings;

public class IssuingDistributionPoint extends ASN1Object {
    private DistributionPointName distributionPoint;
    private boolean indirectCRL;
    private boolean onlyContainsAttributeCerts;
    private boolean onlyContainsCACerts;
    private boolean onlyContainsUserCerts;
    private ReasonFlags onlySomeReasons;
    private ASN1Sequence seq;

    private IssuingDistributionPoint(ASN1Sequence aSN1Sequence0) {
    }

    public IssuingDistributionPoint(DistributionPointName distributionPointName0, boolean z, boolean z1) {
    }

    public IssuingDistributionPoint(DistributionPointName distributionPointName0, boolean z, boolean z1, ReasonFlags reasonFlags0, boolean z2, boolean z3) {
    }

    private void appendObject(StringBuffer stringBuffer0, String s, String s1, String s2) {
        stringBuffer0.append("    ");
        stringBuffer0.append(s1);
        stringBuffer0.append(":");
        stringBuffer0.append(s);
        stringBuffer0.append("    ");
        stringBuffer0.append("    ");
        stringBuffer0.append(s2);
        stringBuffer0.append(s);
    }

    private String booleanToString(boolean z) {
    }

    public DistributionPointName getDistributionPoint() {
    }

    public static IssuingDistributionPoint getInstance(Object object0) {
        if((object0 instanceof IssuingDistributionPoint)) {
            return (IssuingDistributionPoint)object0;
        }
        return object0 == null ? null : new IssuingDistributionPoint(ASN1Sequence.getInstance(object0));
    }

    public static IssuingDistributionPoint getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ReasonFlags getOnlySomeReasons() {
    }

    public boolean isIndirectCRL() {
        return this.indirectCRL;
    }

    public boolean onlyContainsAttributeCerts() {
        return this.onlyContainsAttributeCerts;
    }

    public boolean onlyContainsCACerts() {
    }

    public boolean onlyContainsUserCerts() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
        String s = Strings.lineSeparator();
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append("IssuingDistributionPoint: [");
        stringBuffer0.append(s);
        DistributionPointName distributionPointName0 = this.distributionPoint;
        if(distributionPointName0 != null) {
            this.appendObject(stringBuffer0, s, "distributionPoint", distributionPointName0.toString());
        }
        boolean z = this.onlyContainsUserCerts;
        if(z) {
            this.appendObject(stringBuffer0, s, "onlyContainsUserCerts", this.booleanToString(z));
        }
        boolean z1 = this.onlyContainsCACerts;
        if(z1) {
            this.appendObject(stringBuffer0, s, "onlyContainsCACerts", this.booleanToString(z1));
        }
        ReasonFlags reasonFlags0 = this.onlySomeReasons;
        if(reasonFlags0 != null) {
            this.appendObject(stringBuffer0, s, "onlySomeReasons", reasonFlags0.toString());
        }
        boolean z2 = this.onlyContainsAttributeCerts;
        if(z2) {
            this.appendObject(stringBuffer0, s, "onlyContainsAttributeCerts", this.booleanToString(z2));
        }
        boolean z3 = this.indirectCRL;
        if(z3) {
            this.appendObject(stringBuffer0, s, "indirectCRL", this.booleanToString(z3));
        }
        stringBuffer0.append("]");
        stringBuffer0.append(s);
        return stringBuffer0.toString();
    }
}

