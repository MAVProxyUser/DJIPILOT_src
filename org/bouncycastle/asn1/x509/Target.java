package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class Target extends ASN1Object implements ASN1Choice {
    private GeneralName targGroup;
    private GeneralName targName;
    public static final int targetGroup;
    public static final int targetName;

    public Target(int v, GeneralName generalName0) {
    }

    private Target(ASN1TaggedObject aSN1TaggedObject0) {
    }

    public static Target getInstance(Object object0) {
    }

    public GeneralName getTargetGroup() {
    }

    public GeneralName getTargetName() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

