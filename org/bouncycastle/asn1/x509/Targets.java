package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class Targets extends ASN1Object {
    private ASN1Sequence targets;

    private Targets(ASN1Sequence aSN1Sequence0) {
    }

    public Targets(Target[] arr_target) {
    }

    public static Targets getInstance(Object object0) {
    }

    public Target[] getTargets() {
        Target[] arr_target = new Target[this.targets.size()];
        Enumeration enumeration0 = this.targets.getObjects();
        for(int v = 0; enumeration0.hasMoreElements(); ++v) {
            arr_target[v] = Target.getInstance(enumeration0.nextElement());
        }
        return arr_target;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

