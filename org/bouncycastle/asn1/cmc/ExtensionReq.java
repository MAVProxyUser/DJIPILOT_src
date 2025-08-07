package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.Extension;

public class ExtensionReq extends ASN1Object {
    private final Extension[] extensions;

    private ExtensionReq(ASN1Sequence aSN1Sequence0) {
    }

    public ExtensionReq(Extension extension0) {
    }

    public ExtensionReq(Extension[] arr_extension) {
    }

    public Extension[] getExtensions() {
    }

    public static ExtensionReq getInstance(Object object0) {
        if((object0 instanceof ExtensionReq)) {
            return (ExtensionReq)object0;
        }
        return object0 == null ? null : new ExtensionReq(ASN1Sequence.getInstance(object0));
    }

    public static ExtensionReq getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

