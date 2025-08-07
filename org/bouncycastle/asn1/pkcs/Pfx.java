package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.BERSequence;

public class Pfx extends ASN1Object implements PKCSObjectIdentifiers {
    private ContentInfo contentInfo;
    private MacData macData;

    private Pfx(ASN1Sequence aSN1Sequence0) {
    }

    public Pfx(ContentInfo contentInfo0, MacData macData0) {
    }

    public ContentInfo getAuthSafe() {
    }

    public static Pfx getInstance(Object object0) {
    }

    public MacData getMacData() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(new ASN1Integer(3L));
        aSN1EncodableVector0.add(this.contentInfo);
        MacData macData0 = this.macData;
        if(macData0 != null) {
            aSN1EncodableVector0.add(macData0);
        }
        return new BERSequence(aSN1EncodableVector0);
    }
}

