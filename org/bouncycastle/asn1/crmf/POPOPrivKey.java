package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class POPOPrivKey extends ASN1Object implements ASN1Choice {
    public static final int agreeMAC;
    public static final int dhMAC;
    public static final int encryptedKey;
    private ASN1Encodable obj;
    public static final int subsequentMessage;
    private int tagNo;
    public static final int thisMessage;

    private POPOPrivKey(ASN1TaggedObject aSN1TaggedObject0) {
    }

    public POPOPrivKey(SubsequentMessage subsequentMessage0) {
    }

    public static POPOPrivKey getInstance(Object object0) {
    }

    public static POPOPrivKey getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public int getType() {
    }

    public ASN1Encodable getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

