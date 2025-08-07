package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class RecipientInfo extends ASN1Object implements ASN1Choice {
    ASN1Encodable info;

    public RecipientInfo(ASN1Primitive aSN1Primitive0) {
        this.info = aSN1Primitive0;
    }

    public RecipientInfo(KEKRecipientInfo kEKRecipientInfo0) {
    }

    public RecipientInfo(KeyAgreeRecipientInfo keyAgreeRecipientInfo0) {
    }

    public RecipientInfo(KeyTransRecipientInfo keyTransRecipientInfo0) {
    }

    public RecipientInfo(OtherRecipientInfo otherRecipientInfo0) {
    }

    public RecipientInfo(PasswordRecipientInfo passwordRecipientInfo0) {
    }

    public ASN1Encodable getInfo() {
    }

    public static RecipientInfo getInstance(Object object0) {
    }

    private KEKRecipientInfo getKEKInfo(ASN1TaggedObject aSN1TaggedObject0) {
    }

    public ASN1Integer getVersion() {
    }

    public boolean isTagged() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

