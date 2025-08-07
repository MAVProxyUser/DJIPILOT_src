package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class RecipientEncryptedKey extends ASN1Object {
    private ASN1OctetString encryptedKey;
    private KeyAgreeRecipientIdentifier identifier;

    private RecipientEncryptedKey(ASN1Sequence aSN1Sequence0) {
        this.identifier = KeyAgreeRecipientIdentifier.getInstance(aSN1Sequence0.getObjectAt(0));
        this.encryptedKey = (ASN1OctetString)aSN1Sequence0.getObjectAt(1);
    }

    public RecipientEncryptedKey(KeyAgreeRecipientIdentifier keyAgreeRecipientIdentifier0, ASN1OctetString aSN1OctetString0) {
        this.identifier = keyAgreeRecipientIdentifier0;
        this.encryptedKey = aSN1OctetString0;
    }

    public ASN1OctetString getEncryptedKey() {
    }

    public KeyAgreeRecipientIdentifier getIdentifier() {
    }

    public static RecipientEncryptedKey getInstance(Object object0) {
        if((object0 instanceof RecipientEncryptedKey)) {
            return (RecipientEncryptedKey)object0;
        }
        return object0 == null ? null : new RecipientEncryptedKey(ASN1Sequence.getInstance(object0));
    }

    public static RecipientEncryptedKey getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.identifier);
        aSN1EncodableVector0.add(this.encryptedKey);
        return new DERSequence(aSN1EncodableVector0);
    }
}

