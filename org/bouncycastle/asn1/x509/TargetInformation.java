package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class TargetInformation extends ASN1Object {
    private ASN1Sequence targets;

    private TargetInformation(ASN1Sequence aSN1Sequence0) {
        this.targets = aSN1Sequence0;
    }

    public TargetInformation(Targets targets0) {
    }

    public TargetInformation(Target[] arr_target) {
        this(new Targets(arr_target));
    }

    public static TargetInformation getInstance(Object object0) {
    }

    public Targets[] getTargetsObjects() {
        Targets[] arr_targets = new Targets[this.targets.size()];
        Enumeration enumeration0 = this.targets.getObjects();
        for(int v = 0; enumeration0.hasMoreElements(); ++v) {
            arr_targets[v] = Targets.getInstance(enumeration0.nextElement());
        }
        return arr_targets;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

