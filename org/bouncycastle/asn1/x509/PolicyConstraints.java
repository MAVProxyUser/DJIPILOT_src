package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class PolicyConstraints extends ASN1Object {
    private BigInteger inhibitPolicyMapping;
    private BigInteger requireExplicitPolicyMapping;

    public PolicyConstraints(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    private PolicyConstraints(ASN1Sequence aSN1Sequence0) {
        for(int v = 0; v != aSN1Sequence0.size(); ++v) {
            ASN1TaggedObject aSN1TaggedObject0 = ASN1TaggedObject.getInstance(aSN1Sequence0.getObjectAt(v));
            if(aSN1TaggedObject0.getTagNo() == 0) {
                this.requireExplicitPolicyMapping = ASN1Integer.getInstance(aSN1TaggedObject0, false).getValue();
            }
            else {
                if(aSN1TaggedObject0.getTagNo() != 1) {
                    throw new IllegalArgumentException("Unknown tag encountered.");
                }
                this.inhibitPolicyMapping = ASN1Integer.getInstance(aSN1TaggedObject0, false).getValue();
            }
        }
    }

    public static PolicyConstraints fromExtensions(Extensions extensions0) {
        return PolicyConstraints.getInstance(extensions0.getExtensionParsedValue(Extension.policyConstraints));
    }

    public BigInteger getInhibitPolicyMapping() {
    }

    public static PolicyConstraints getInstance(Object object0) {
    }

    public BigInteger getRequireExplicitPolicyMapping() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

