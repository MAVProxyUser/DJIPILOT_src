package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class NameConstraints extends ASN1Object {
    private GeneralSubtree[] excluded;
    private GeneralSubtree[] permitted;

    private NameConstraints(ASN1Sequence aSN1Sequence0) {
    }

    public NameConstraints(GeneralSubtree[] arr_generalSubtree, GeneralSubtree[] arr_generalSubtree1) {
    }

    private static GeneralSubtree[] cloneSubtree(GeneralSubtree[] arr_generalSubtree) {
    }

    private GeneralSubtree[] createArray(ASN1Sequence aSN1Sequence0) {
    }

    public GeneralSubtree[] getExcludedSubtrees() {
    }

    public static NameConstraints getInstance(Object object0) {
    }

    public GeneralSubtree[] getPermittedSubtrees() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

